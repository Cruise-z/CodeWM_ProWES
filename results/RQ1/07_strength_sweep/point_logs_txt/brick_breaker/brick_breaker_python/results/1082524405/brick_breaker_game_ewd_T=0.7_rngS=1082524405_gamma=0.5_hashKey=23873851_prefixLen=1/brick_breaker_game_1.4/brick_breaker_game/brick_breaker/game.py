"""
Game lifecycle orchestration for the Brick Breaker game.

This module manages the main game loop, initializes game entities,
and coordinates the interaction between game components.
"""

import pygame
from typing import List, Optional
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import check_collision, handle_ball_collision
from .score import Score


class Game:
    """
    Main game class that orchestrates the Brick Breaker gameplay.
    
    This class handles the game loop, entity management, collision detection,
    and score tracking.
    """

    def __init__(self, width: int = 800, height: int = 600) -> None:
        """
        Initialize the game with default window dimensions.
        
        Args:
            width: Window width in pixels (default: 800)
            height: Window height in pixels (default: 600)
        """
        self.width: int = width
        self.height: int = height
        
        # Initialize pygame
        pygame.init()
        
        # Create game window
        self.screen = pygame.display.set_mode((width, height))
        pygame.display.set_caption("Brick Breaker")
        
        # Clock for controlling frame rate
        self.clock = pygame.time.Clock()
        
        # Game entities
        self.ball: Optional[Ball] = None
        self.paddle: Optional[Paddle] = None
        self.bricks: List[Brick] = []
        self.score: Optional[Score] = None
        
        # Game state
        self.running: bool = False
        self.lives: int = 3
        
        # Initialize game entities
        self._initialize_entities()

    def _initialize_entities(self) -> None:
        """Initialize all game entities with default values."""
        # Initialize ball
        self.ball = Ball(
            x=self.width // 2,
            y=self.height // 2,
            dx=5.0,
            dy=-5.0
        )
        
        # Initialize paddle
        paddle_width = 100
        paddle_height = 10
        self.paddle = Paddle(
            x=(self.width - paddle_width) // 2,
            y=self.height - 30,
            width=paddle_width,
            height=paddle_height
        )
        
        # Initialize bricks
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        bricks_per_row = self.width // (brick_width + brick_padding)
        brick_rows = 5
        
        self.bricks.clear()
        for row in range(brick_rows):
            for col in range(bricks_per_row):
                x = col * (brick_width + brick_padding) + brick_padding
                y = row * (brick_height + brick_padding) + brick_padding + 50
                
                # Different point values for different rows
                points = 10 * (row + 1)
                self.bricks.append(Brick(x, y, brick_width, brick_height, points))
        
        # Initialize score
        self.score = Score()

    def _handle_events(self) -> None:
        """Handle pygame events."""
        for event in pygame.event.get():
            if event.type == pygame.QUIT:
                self.running = False

    def _update(self) -> None:
        """Update game state for one frame."""
        # Move the ball
        self.ball.move()
        
        # Handle ball collision with walls
        if self.ball.x <= 0 or self.ball.x >= self.width - 10:
            self.ball.bounce(horizontal=True)
        if self.ball.y <= 0:
            self.ball.bounce(vertical=True)
            
        # Handle ball collision with paddle
        if check_collision(self.ball, self.paddle):
            handle_ball_collision(self.ball, self.paddle)
            
        # Handle ball collision with bricks
        for brick in self.bricks:
            if not brick.destroyed and check_collision(self.ball, brick):
                handle_ball_collision(self.ball, brick)
                brick.destroy()
                self.score.update(brick.points)
                break  # Only handle one collision per frame
        
        # Check if ball is out of bounds (lose a life)
        if self.ball.y > self.height:
            self.lives -= 1
            if self.lives <= 0:
                self.running = False
            else:
                # Reset ball position
                self.ball.x = self.width // 2
                self.ball.y = self.height // 2
                self.ball.dx = 5.0
                self.ball.dy = -5.0
        
        # Check win condition
        destroyed_bricks = sum(1 for brick in self.bricks if brick.destroyed)
        if self.score.is_win(len(self.bricks), destroyed_bricks):
            self.running = False

    def _draw(self) -> None:
        """Draw all game elements to the screen."""
        # Fill background
        self.screen.fill((0, 0, 0))
        
        # Draw paddle
        pygame.draw.rect(
            self.screen,
            (255, 255, 255),
            (self.paddle.x, self.paddle.y, self.paddle.width, self.paddle.height)
        )
        
        # Draw ball
        pygame.draw.circle(
            self.screen,
            (255, 255, 255),
            (int(self.ball.x), int(self.ball.y)),
            5
        )
        
        # Draw bricks
        for brick in self.bricks:
            if not brick.destroyed:
                pygame.draw.rect(
                    self.screen,
                    (255, 0, 0),
                    (brick.x, brick.y, brick.width, brick.height)
                )
        
        # Draw score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self.score.value}", True, (255, 255, 255))
        self.screen.blit(score_text, (10, 10))
        
        # Draw lives
        lives_text = font.render(f"Lives: {self.lives}", True, (255, 255, 255))
        self.screen.blit(lives_text, (10, 50))
        
        # Update display
        pygame.display.flip()

    def run(self) -> None:
        """
        Run the main game loop.
        
        This method initializes the game and continues running until the
        game ends (win/lose condition or user closes window).
        """
        self.running = True
        
        while self.running:
            self._handle_events()
            self._update()
            self._draw()
            
            # Control frame rate
            self.clock.tick(60)
        
        # Clean up
        pygame.quit()