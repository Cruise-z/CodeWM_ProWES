"""Game orchestration module for the Brick Breaker game."""

import pygame
from typing import List, Optional, Tuple

from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import check_collision, calculate_collision_normal
from .score import Score


class Game:
    """Orchestrates the main game loop and manages game entities."""

    def __init__(self, screen_width: int = 800, screen_height: int = 600):
        """Initialize the game with default screen size.

        Args:
            screen_width: Width of the game screen.
            screen_height: Height of the game screen.
        """
        self._screen_width = screen_width
        self._screen_height = screen_height
        
        # Initialize game objects
        self._ball = Ball()
        self._paddle = Paddle()
        self._bricks: List[Brick] = []
        self._score = Score()
        
        # Initialize pygame
        pygame.init()
        self._screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Brick Breaker")
        self._clock = pygame.time.Clock()

    @property
    def ball(self) -> Ball:
        """Get the game ball."""
        return self._ball

    @property
    def paddle(self) -> Paddle:
        """Get the game paddle."""
        return self._paddle

    @property
    def bricks(self) -> List[Brick]:
        """Get the list of bricks in the game."""
        return self._bricks

    @property
    def score(self) -> Score:
        """Get the score tracker."""
        return self._score

    def _setup_bricks(self) -> None:
        """Setup initial bricks for the game."""
        # Clear existing bricks
        self._bricks.clear()
        
        # Create a grid of bricks
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        rows = 5
        cols = 10
        
        start_x = (self._screen_width - (cols * (brick_width + brick_padding) - brick_padding)) // 2
        start_y = 50
        
        for row in range(rows):
            for col in range(cols):
                x = start_x + col * (brick_width + brick_padding)
                y = start_y + row * (brick_height + brick_padding)
                self._bricks.append(Brick((x, y), brick_width, brick_height))

    def _handle_input(self) -> None:
        """Handle keyboard input for paddle movement."""
        keys = pygame.key.get_pressed()
        direction = 0
        if keys[pygame.K_LEFT]:
            direction = -1
        elif keys[pygame.K_RIGHT]:
            direction = 1
            
        self._paddle.move(direction)
        # Clamp paddle position to screen bounds
        self._paddle.clamp_position(0, self._screen_width - self._paddle.width)

    def _update_game_state(self) -> bool:
        """Update the game state including ball movement and collision detection.

        Returns:
            bool: False if game should exit, True otherwise.
        """
        # Handle user input
        self._handle_input()
        
        # Move the ball
        self._ball.move()
        
        # Get ball position and radius
        ball_pos = self._ball.position
        ball_radius = self._ball.radius
        
        # Check collision with walls
        x, y = ball_pos
        if x <= ball_radius or x >= self._screen_width - ball_radius:
            # Reverse horizontal velocity
            vel_x, vel_y = self._ball.velocity
            self._ball.velocity = (-vel_x, vel_y)
            
        if y <= ball_radius:
            # Reverse vertical velocity
            vel_x, vel_y = self._ball.velocity
            self._ball.velocity = (vel_x, -vel_y)
            
        # Check collision with paddle
        paddle_rect = (self._paddle.position[0], self._paddle.position[1],
                       self._paddle.width, self._paddle.height)
        ball_rect = (ball_pos[0] - ball_radius, ball_pos[1] - ball_radius,
                     ball_radius * 2, ball_radius * 2)
        
        if check_collision(paddle_rect, ball_rect):
            # Calculate collision normal for bounce
            normal = (0, -1)  # Bounce upward
            self._ball.bounce(normal)
            
        # Check collision with bricks
        for brick in self._bricks:
            if brick.is_destroyed:
                continue
                
            brick_rect = (brick.position[0], brick.position[1],
                         brick.width, brick.height)
            ball_rect = (ball_pos[0] - ball_radius, ball_pos[1] - ball_radius,
                         ball_radius * 2, ball_radius * 2)
            
            if check_collision(brick_rect, ball_rect):
                # Calculate collision normal
                normal = calculate_collision_normal(
                    ball_pos, ball_radius,
                    brick.position, brick.width, brick.height
                )
                
                # Bounce the ball
                self._ball.bounce(normal)
                
                # Destroy the brick
                brick.destroy()
                
                # Update score
                self._score.update(self._bricks)
                break  # Only process first collision
                
        # Check if ball falls below paddle (lose condition)
        if y > self._screen_height:
            # In a more complete game, this would trigger a loss
            # For now we'll just continue the game
            pass
            
        # Check win condition
        if self._score.is_win(len(self._bricks)):
            return False  # Exit game on win
            
        return True  # Continue game

    def _draw(self) -> None:
        """Draw all game elements to the screen."""
        # Fill background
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
            (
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
                    (
                        brick.position[0],
                        brick.position[1],
                        brick.width,
                        brick.height
                    )
                )
        
        # Draw score
        font = pygame.font.SysFont(None, 36)
        score_text = font.render(f"Score: {self._score.current_score}", True, (255, 255, 255))
        self._screen.blit(score_text, (10, 10))
        
        # Update display
        pygame.display.flip()

    def run(self) -> str:
        """Run the main game loop.

        Returns:
            str: The final game result message.
        """
        # Setup initial bricks
        self._setup_bricks()
        
        # Main game loop
        running = True
        while running:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    running = False
                    
            # Update game state
            running = self._update_game_state()
            
            # Draw everything
            self._draw()
            
            # Cap the frame rate
            self._clock.tick(60)
            
        # Clean up
        pygame.quit()
        
        # Return appropriate message based on win/loss
        if self._score.is_win(len(self._bricks)):
            return "Congratulations! You won!"
        else:
            return "Game Over! Try again."