"""Game orchestration module for the brick breaker game."""

import pygame
from typing import List, Optional
from brick_breaker.ball import Ball
from brick_breaker.paddle import Paddle
from brick_breaker.brick import Brick
from brick_breaker.collision import (
    detect_collision,
    detect_brick_collision,
    resolve_ball_paddle_collision,
    resolve_ball_brick_collision
)
from brick_breaker.score import Score


class Game:
    """Orchestrates the game lifecycle and manages game entities."""

    def __init__(self, screen_width: int = 800, screen_height: int = 600) -> None:
        """Initialize the game with default screen dimensions.
        
        Args:
            screen_width: Width of the game screen (default is 800).
            screen_height: Height of the game screen (default is 600).
        """
        self._screen_width = screen_width
        self._screen_height = screen_height
        
        # Initialize game entities
        self._ball = Ball(400, 300, 5, 5)
        self._paddle = Paddle(360, 550, 80, 10)
        
        # Create bricks (5 rows, 10 columns)
        self._bricks: List[Brick] = []
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        brick_start_x = brick_padding
        brick_start_y = 50
        
        for row in range(5):
            for col in range(10):
                x = brick_start_x + col * (brick_width + brick_padding)
                y = brick_start_y + row * (brick_height + brick_padding)
                # Alternate colors for visual appeal
                color = (255, 0, 0) if row % 2 == 0 else (0, 255, 0)
                self._bricks.append(Brick(x, y, brick_width, brick_height, color))
        
        # Initialize score tracking
        self._score = Score()
        
        # Game state
        self._running = False
        self._clock = pygame.time.Clock()

    @property
    def ball(self) -> Ball:
        """Get the ball entity."""
        return self._ball

    @property
    def paddle(self) -> Paddle:
        """Get the paddle entity."""
        return self._paddle

    @property
    def bricks(self) -> List[Brick]:
        """Get the list of bricks."""
        return self._bricks

    @property
    def score(self) -> Score:
        """Get the score tracker."""
        return self._score

    def _handle_input(self) -> None:
        """Handle keyboard input for paddle movement."""
        keys = pygame.key.get_pressed()
        direction = 0
        if keys[pygame.K_LEFT]:
            direction = -1
        elif keys[pygame.K_RIGHT]:
            direction = 1
        
        self._paddle.move(direction)

    def _update_game_state(self) -> None:
        """Update the game state including ball movement and collision detection."""
        # Move the ball
        self._ball.move()
        
        # Handle collisions with walls
        if self._ball.x - self._ball.radius <= 0 or self._ball.x + self._ball.radius >= self._screen_width:
            self._ball.bounce(horizontal=True)
        if self._ball.y - self._ball.radius <= 0:
            self._ball.bounce(vertical=True)
            
        # Handle collision with paddle
        if detect_collision(self._ball, self._paddle):
            resolve_ball_paddle_collision(self._ball, self._paddle)
            
        # Handle collisions with bricks
        for brick in self._bricks:
            if detect_brick_collision(self._ball, brick):
                resolve_ball_brick_collision(self._ball, brick)
                break  # Only collide with one brick per frame
                
        # Update score
        self._score.update(self._bricks)

    def _render(self, screen: pygame.Surface) -> None:
        """Render all game entities to the screen."""
        # Fill screen with black
        screen.fill((0, 0, 0))
        
        # Draw ball
        pygame.draw.circle(
            screen,
            (255, 255, 255),
            (int(self._ball.x), int(self._ball.y)),
            self._ball.radius
        )
        
        # Draw paddle
        pygame.draw.rect(
            screen,
            (255, 255, 255),
            pygame.Rect(
                int(self._paddle.x),
                int(self._paddle.y),
                int(self._paddle.width),
                int(self._paddle.height)
            )
        )
        
        # Draw bricks
        for brick in self._bricks:
            if not brick.is_destroyed:
                pygame.draw.rect(
                    screen,
                    brick.color,
                    pygame.Rect(
                        int(brick.x),
                        int(brick.y),
                        int(brick.width),
                        int(brick.height)
                    )
                )
        
        # Draw score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self._score.current_score}", True, (255, 255, 255))
        screen.blit(score_text, (10, 10))

    def run(self) -> None:
        """Run the main game loop."""
        pygame.init()
        screen = pygame.display.set_mode((self._screen_width, self._screen_height))
        pygame.display.set_caption("Brick Breaker")
        
        self._running = True
        
        while self._running:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    self._running = False
                    
            # Handle input
            self._handle_input()
            
            # Update game state
            self._update_game_state()
            
            # Render
            self._render(screen)
            
            # Update display
            pygame.display.flip()
            
            # Control game speed
            self._clock.tick(60)
            
        pygame.quit()