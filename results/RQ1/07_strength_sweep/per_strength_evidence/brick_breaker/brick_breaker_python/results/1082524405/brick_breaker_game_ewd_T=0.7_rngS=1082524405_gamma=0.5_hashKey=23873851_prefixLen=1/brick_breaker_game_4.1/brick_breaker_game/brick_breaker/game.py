"""Orchestration module for the Brick Breaker game."""

import pygame
from typing import Optional, List

from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import check_collision, calculate_collision_normal
from .score import Score


class Game:
    """Main game class that orchestrates the game lifecycle."""

    def __init__(self, screen_width: int = 800, screen_height: int = 600):
        """Initialize the game with default screen size.

        Args:
            screen_width: Width of the game screen.
            screen_height: Height of the game screen.
        """
        self._screen_width = screen_width
        self._screen_height = screen_height
        self._screen = None
        self._clock = None
        self._ball = None
        self._paddle = None
        self._bricks = []
        self._score = None
        self._running = False
        
        # Initialize game objects
        self._initialize_game_objects()

    def _initialize_game_objects(self) -> None:
        """Initialize all game objects."""
        # Initialize ball
        self._ball = Ball(
            position=(self._screen_width // 2, self._screen_height // 2),
            velocity=(3, -3)
        )
        
        # Initialize paddle
        self._paddle = Paddle(
            position=(self._screen_width // 2 - 50, self._screen_height - 30)
        )
        
        # Initialize bricks
        self._bricks = []
        brick_rows = 5
        brick_cols = 10
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        brick_offset_x = (self._screen_width - (brick_cols * (brick_width + brick_padding))) // 2
        
        for row in range(brick_rows):
            for col in range(brick_cols):
                x = brick_offset_x + col * (brick_width + brick_padding)
                y = 50 + row * (brick_height + brick_padding)
                self._bricks.append(Brick(position=(x, y)))
        
        # Initialize score
        self._score = Score()

    def _handle_input(self) -> None:
        """Handle keyboard input for paddle movement."""
        keys = pygame.key.get_pressed()
        direction = 0
        if keys[pygame.K_LEFT]:
            direction = -1
        elif keys[pygame.K_RIGHT]:
            direction = 1
        
        self._paddle.move(direction)
        self._paddle.clamp_position(0, self._screen_width - self._paddle.width)

    def _update_game_state(self) -> bool:
        """Update the game state including ball movement and collision detection.

        Returns:
            bool: False if the game should stop, True otherwise.
        """
        # Handle input
        self._handle_input()
        
        # Move the ball
        self._ball.move()
        
        # Check collisions with walls
        self._handle_wall_collisions()
        
        # Check collision with paddle
        self._handle_paddle_collision()
        
        # Check collision with bricks
        self._handle_brick_collisions()
        
        # Check win condition
        if self._score.is_win(len(self._bricks), sum(1 for brick in self._bricks if brick.is_destroyed)):
            return False
            
        # Check loss condition (simple version - ball falls below paddle)
        if self._ball.position[1] > self._screen_height:
            return False
            
        return True

    def _handle_wall_collisions(self) -> None:
        """Handle collisions with screen boundaries."""
        x, y = self._ball.position
        dx, dy = self._ball.velocity
        radius = self._ball.radius
        
        # Left and right walls
        if x - radius <= 0 or x + radius >= self._screen_width:
            dx = -dx
            
        # Top wall
        if y - radius <= 0:
            dy = -dy
            
        # Update velocity
        self._ball.velocity = (dx, dy)

    def _handle_paddle_collision(self) -> None:
        """Handle collision with the paddle."""
        ball_pos = self._ball.position
        ball_radius = self._ball.radius
        paddle_pos = self._paddle.position
        paddle_width = self._paddle.width
        paddle_height = self._paddle.height
        
        # Create paddle rectangle for collision detection
        paddle_rect = (
            paddle_pos[0],
            paddle_pos[1],
            paddle_width,
            paddle_height
        )
        
        # Create ball rectangle for collision detection
        ball_rect = (
            ball_pos[0] - ball_radius,
            ball_pos[1] - ball_radius,
            ball_radius * 2,
            ball_radius * 2
        )
        
        # Check collision
        if check_collision(paddle_rect, ball_rect):
            # Calculate collision normal (bounce up)
            normal = (0, -1)
            self._ball.bounce(normal)
            
            # Add some horizontal movement to prevent the ball from getting stuck
            current_dx, current_dy = self._ball.velocity
            if current_dx == 0:
                new_dx = 3 if pygame.time.get_ticks() % 2 == 0 else -3
                self._ball.velocity = (new_dx, -abs(current_dy))

    def _handle_brick_collisions(self) -> None:
        """Handle collisions with bricks."""
        ball_pos = self._ball.position
        ball_radius = self._ball.radius
        ball_rect = (
            ball_pos[0] - ball_radius,
            ball_pos[1] - ball_radius,
            ball_radius * 2,
            ball_radius * 2
        )
        
        # Check collision with each brick
        for brick in self._bricks:
            if brick.is_destroyed:
                continue
                
            brick_rect = (
                brick.position[0],
                brick.position[1],
                brick.width,
                brick.height
            )
            
            if check_collision(ball_rect, brick_rect):
                # Calculate collision normal
                normal = calculate_collision_normal(
                    ball_pos, 
                    ball_radius,
                    brick.position,
                    brick.width,
                    brick.height
                )
                
                # Bounce the ball
                self._ball.bounce(normal)
                
                # Destroy the brick
                brick.destroy()
                
                # Update score
                self._score.update(10)
                break  # Only handle first collision per frame

    def run(self) -> Optional[str]:
        """Run the main game loop.

        Returns:
            Optional[str]: Result of the game run ("win", "lose", or None if interrupted).
        """
        # Initialize pygame
        pygame.init()
        self._screen = pygame.display.set_mode((self._screen_width, self._screen_height))
        pygame.display.set_caption("Brick Breaker")
        self._clock = pygame.time.Clock()
        
        self._running = True
        
        # Main game loop
        while self._running:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    self._running = False
                    
            # Update game state
            if not self._update_game_state():
                self._running = False
                
            # Draw everything
            self._draw()
            
            # Cap the frame rate
            self._clock.tick(60)
            
        # Clean up
        pygame.quit()
        
        # Determine game result
        destroyed_bricks = sum(1 for brick in self._bricks if brick.is_destroyed)
        result = self._score.get_game_result(len(self._bricks), destroyed_bricks)
        return result

    def _draw(self) -> None:
        """Draw all game elements."""
        # Fill screen with black
        self._screen.fill((0, 0, 0))
        
        # Draw ball
        pygame.draw.circle(
            self._screen,
            (255, 255, 255),
            (int(self._ball.position[0]), int(self._ball.position[1])),
            self._ball.radius
        )
        
        # Draw paddle
        pygame.draw.rect(
            self._screen,
            (255, 255, 255),
            pygame.Rect(
                self._paddle.position[0],
                self._paddle.position[1],
                self._paddle.width,
                self._paddle.height
            )
        )
        
        # Draw bricks
        for brick in self._bricks:
            if not brick.is_destroyed:
                pygame.draw.rect(
                    self._screen,
                    (255, 0, 0),
                    pygame.Rect(
                        brick.position[0],
                        brick.position[1],
                        brick.width,
                        brick.height
                    )
                )
        
        # Draw score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self._score.current_score}", True, (255, 255, 255))
        self._screen.blit(score_text, (10, 10))
        
        # Update display
        pygame.display.flip()