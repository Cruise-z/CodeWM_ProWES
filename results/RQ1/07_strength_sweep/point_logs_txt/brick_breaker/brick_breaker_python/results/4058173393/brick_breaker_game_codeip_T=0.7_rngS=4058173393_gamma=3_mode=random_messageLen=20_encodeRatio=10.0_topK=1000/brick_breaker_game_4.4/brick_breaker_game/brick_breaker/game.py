"""Game orchestration module for the Brick Breaker game."""

import pygame
from typing import List, Optional
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import (
    check_collision,
    check_brick_collision,
    handle_ball_paddle_collision,
    handle_ball_brick_collision
)
from .score import Score


class Game:
    """Orchestrates the game lifecycle and manages game entities."""

    def __init__(self, screen_width: int = 800, screen_height: int = 600):
        """Initialize the game with default screen dimensions.

        Args:
            screen_width: Width of the game screen
            screen_height: Height of the game screen
        """
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.ball: Optional[Ball] = None
        self.paddle: Optional[Paddle] = None
        self.bricks: List[Brick] = []
        self.score: Optional[Score] = None
        self.running = False

    def _initialize_entities(self) -> None:
        """Initialize game entities."""
        # Initialize ball
        self.ball = Ball(
            x=self.screen_width // 2,
            y=self.screen_height // 2
        )
        
        # Initialize paddle
        self.paddle = Paddle(
            x=self.screen_width // 2 - 40,
            y=self.screen_height - 30
        )
        
        # Initialize bricks
        self.bricks = []
        brick_rows = 5
        brick_cols = 10
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        brick_offset_x = 50
        brick_offset_y = 50
        
        for row in range(brick_rows):
            for col in range(brick_cols):
                x = brick_offset_x + col * (brick_width + brick_padding)
                y = brick_offset_y + row * (brick_height + brick_padding)
                # Alternate colors for visual appeal
                color = (
                    255 if row % 2 == 0 else 0,
                    0 if row % 3 == 0 else 255,
                    0 if row % 2 != 0 else 255
                )
                self.bricks.append(Brick(x, y, brick_width, brick_height, color))
        
        # Initialize score
        self.score = Score()

    def _handle_input(self) -> None:
        """Process player input for paddle movement."""
        keys = pygame.key.get_pressed()
        if keys[pygame.K_LEFT]:
            self.paddle.move('left')
        if keys[pygame.K_RIGHT]:
            self.paddle.move('right')
        
        # Keep paddle within screen bounds
        self.paddle.keep_in_bounds(self.screen_width)

    def _update_game_state(self) -> None:
        """Update the game state including ball movement and collision handling."""
        # Move the ball
        self.ball.move()
        
        # Handle collisions with walls
        if self.ball.rect.left <= 0 or self.ball.rect.right >= self.screen_width:
            self.ball.bounce('horizontal')
        if self.ball.rect.top <= 0:
            self.ball.bounce('vertical')
        
        # Handle collision with paddle
        if check_collision(self.ball, self.paddle):
            handle_ball_paddle_collision(self.ball, self.paddle)
        
        # Handle collisions with bricks
        for brick in self.bricks:
            if not brick.destroyed and check_brick_collision(self.ball, brick):
                handle_ball_brick_collision(self.ball, brick)
                break  # Only process the first collision to avoid issues
        
        # Update score
        if self.score:
            self.score.update(self.bricks)
        
        # Check win condition
        if self.score and self.score.is_win(self.bricks):
            self.running = False

    def run(self) -> str:
        """Run the main game loop.

        Returns:
            str: A message indicating the game has finished.
        """
        # Initialize pygame
        pygame.init()
        
        # Set up the display
        screen = pygame.display.set_mode((self.screen_width, self.screen_height))
        pygame.display.set_caption("Brick Breaker")
        
        # Initialize game entities
        self._initialize_entities()
        
        # Set up clock for controlling frame rate
        clock = pygame.time.Clock()
        
        # Main game loop
        self.running = True
        while self.running:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    self.running = False
            
            # Handle input
            self._handle_input()
            
            # Update game state
            self._update_game_state()
            
            # Draw everything
            screen.fill((0, 0, 0))  # Clear screen with black
            
            # Draw ball
            pygame.draw.circle(
                screen,
                (255, 255, 255),
                (self.ball.rect.centerx, self.ball.rect.centery),
                self.ball.radius
            )
            
            # Draw paddle
            pygame.draw.rect(
                screen,
                (0, 255, 0),
                self.paddle.rect
            )
            
            # Draw bricks
            for brick in self.bricks:
                if not brick.destroyed:
                    pygame.draw.rect(
                        screen,
                        brick.color,
                        brick.rect
                    )
            
            # Draw score
            if self.score:
                font = pygame.font.Font(None, 36)
                score_text = font.render(f"Score: {self.score.value}", True, (255, 255, 255))
                screen.blit(score_text, (10, 10))
            
            # Update display
            pygame.display.flip()
            
            # Control frame rate
            clock.tick(60)
        
        # Clean up
        pygame.quit()
        return "Game finished"