"""
Game orchestration module for the brick breaker game.

This module coordinates the game lifecycle, including initialization,
main game loop, event handling, updating game state, and rendering.
"""

import pygame
from typing import List, Optional
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import handle_ball_collision
from .score import Score


class Game:
    """
    Main game class that orchestrates the brick breaker gameplay.
    
    This class manages the game loop, handles user input, updates game state,
    and renders the game world.
    """

    def __init__(self, screen_width: int = 800, screen_height: int = 600) -> None:
        """
        Initialize the game with default settings.
        
        Args:
            screen_width: Width of the game window (default: 800)
            screen_height: Height of the game window (default: 600)
        """
        # Initialize pygame
        pygame.init()
        
        # Game window setup
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Brick Breaker")
        
        # Game clock for consistent frame rate
        self.clock = pygame.time.Clock()
        
        # Game state
        self.running = False
        
        # Initialize game entities
        self.ball: Optional[Ball] = None
        self.paddle: Optional[Paddle] = None
        self.bricks: List[Brick] = []
        self.score: Optional[Score] = None
        
        # Initialize game components
        self._initialize_game()

    def _initialize_game(self) -> None:
        """Initialize all game components."""
        # Create ball at center of screen
        self.ball = Ball(
            x=self.screen_width // 2,
            y=self.screen_height // 2
        )
        
        # Create paddle at bottom center
        self.paddle = Paddle(
            x=self.screen_width // 2,
            y=self.screen_height - 50
        )
        
        # Create bricks in a grid pattern
        self.bricks = []
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        rows = 5
        cols = 10
        
        for row in range(rows):
            for col in range(cols):
                x = col * (brick_width + brick_padding) + brick_padding
                y = row * (brick_height + brick_padding) + brick_padding + 50
                brick = Brick(x, y)
                self.bricks.append(brick)
        
        # Initialize score
        self.score = Score()

    def _handle_events(self) -> None:
        """Handle pygame events."""
        for event in pygame.event.get():
            if event.type == pygame.QUIT:
                self.running = False
            elif event.type == pygame.KEYDOWN:
                if event.key == pygame.K_ESCAPE:
                    self.running = False

    def _update(self) -> None:
        """Update game state."""
        if not self.ball or not self.paddle or not self.score:
            return
            
        # Move the ball
        self.ball.move()
        
        # Move the paddle
        keys = pygame.key.get_pressed()
        direction = 0
        if keys[pygame.K_LEFT]:
            direction = -1
        elif keys[pygame.K_RIGHT]:
            direction = 1
        self.paddle.move(direction)
        
        # Check for collisions
        # Ball with walls
        if self.ball.x - self.ball.radius <= 0 or self.ball.x + self.ball.radius >= self.screen_width:
            self.ball.bounce(horizontal=True)
        if self.ball.y - self.ball.radius <= 0:
            self.ball.bounce(vertical=True)
            
        # Ball with paddle
        if self.ball.rect.colliderect(self.paddle.rect):
            bounce_horizontal, bounce_vertical = handle_ball_collision(
                self.ball.rect, 
                self.paddle.rect
            )
            if bounce_horizontal or bounce_vertical:
                self.ball.bounce(horizontal=bounce_horizontal, vertical=bounce_vertical)
        
        # Ball with bricks
        for brick in self.bricks:
            if not brick.is_destroyed() and self.ball.rect.colliderect(brick.rect):
                bounce_horizontal, bounce_vertical = handle_ball_collision(
                    self.ball.rect,
                    brick.rect
                )
                if bounce_horizontal or bounce_vertical:
                    self.ball.bounce(horizontal=bounce_horizontal, vertical=bounce_vertical)
                brick.destroy()
                break
        
        # Update score
        self.score.update(self.bricks)
        
        # Check win condition
        if self.score.is_win(self.bricks):
            self.running = False
            
        # Check loss condition
        if self.score.is_loss(self.ball.y, self.screen_height):
            self.running = False

    def _draw(self) -> None:
        """Draw all game elements."""
        # Fill screen with black
        self.screen.fill((0, 0, 0))
        
        # Draw ball
        if self.ball:
            pygame.draw.circle(
                self.screen,
                (255, 255, 255),
                (int(self.ball.x), int(self.ball.y)),
                self.ball.radius
            )
        
        # Draw paddle
        if self.paddle:
            pygame.draw.rect(
                self.screen,
                (0, 255, 0),
                self.paddle.rect
            )
        
        # Draw bricks
        for brick in self.bricks:
            if not brick.is_destroyed():
                pygame.draw.rect(
                    self.screen,
                    brick.color,
                    brick.rect
                )
        
        # Draw score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self.score.get_score()}", True, (255, 255, 255))
        self.screen.blit(score_text, (10, 10))
        
        # Update display
        pygame.display.flip()

    def run(self) -> None:
        """
        Run the main game loop.
        
        This method controls the game execution cycle including:
        - Handling events
        - Updating game state
        - Rendering graphics
        - Maintaining frame rate
        """
        self.running = True
        
        while self.running:
            self._handle_events()
            self._update()
            self._draw()
            
            # Control game speed (60 FPS)
            self.clock.tick(60)
        
        # Clean up pygame
        pygame.quit()