"""
Game lifecycle orchestration for the Brick Breaker game.

This module manages the main game loop, initializes game entities,
and coordinates the interaction between different game components.
"""

import pygame
from typing import List, Optional
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import check_collision
from .score import Score


class Game:
    """
    Main game class that orchestrates the Brick Breaker gameplay.
    
    This class handles the game loop, entity management, collision detection,
    and score tracking.
    """
    
    def __init__(self, screen_width: int = 800, screen_height: int = 600) -> None:
        """
        Initialize the game with default settings.
        
        Args:
            screen_width: Width of the game screen (default: 800)
            screen_height: Height of the game screen (default: 600)
        """
        # Initialize Pygame
        pygame.init()
        
        # Screen setup
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Brick Breaker")
        
        # Game entities
        self.ball: Optional[Ball] = None
        self.paddle: Optional[Paddle] = None
        self.bricks: List[Brick] = []
        self.score: Optional[Score] = None
        
        # Game state
        self.running = False
        
        # Initialize game entities
        self._initialize_entities()
    
    def _initialize_entities(self) -> None:
        """Initialize all game entities with default values."""
        # Create ball at center of screen
        ball_x = self.screen_width // 2
        ball_y = self.screen_height // 2
        self.ball = Ball(ball_x, ball_y)
        
        # Create paddle at bottom center
        paddle_x = (self.screen_width - 80) // 2
        paddle_y = self.screen_height - 30
        self.paddle = Paddle(paddle_x, paddle_y)
        
        # Create bricks in a grid pattern
        self.bricks = []
        brick_width = 75
        brick_height = 20
        brick_rows = 5
        brick_cols = 10
        brick_padding = 5
        start_x = (self.screen_width - (brick_cols * (brick_width + brick_padding))) // 2
        start_y = 50
        
        for row in range(brick_rows):
            for col in range(brick_cols):
                x = start_x + col * (brick_width + brick_padding)
                y = start_y + row * (brick_height + brick_padding)
                # Alternate colors for visual appeal
                colors = [(255, 0, 0), (255, 165, 0), (255, 255, 0), (0, 255, 0), (0, 0, 255)]
                color = colors[row % len(colors)]
                self.bricks.append(Brick(x, y, brick_width, brick_height, color))
        
        # Initialize score
        self.score = Score()
        self.score.set_total_bricks(len(self.bricks))
    
    def _handle_events(self) -> None:
        """Process game events like keyboard input."""
        for event in pygame.event.get():
            if event.type == pygame.QUIT:
                self.running = False
    
    def _handle_input(self) -> None:
        """Handle player input for paddle movement."""
        keys = pygame.key.get_pressed()
        if keys[pygame.K_LEFT]:
            self.paddle.move('left', self.screen_width)
        if keys[pygame.K_RIGHT]:
            self.paddle.move('right', self.screen_width)
    
    def _update(self) -> None:
        """Update game state including ball movement and collision detection."""
        if not self.ball or not self.paddle:
            return
            
        # Move the ball
        self.ball.move()
        
        # Ball collision with walls
        if self.ball.rect.left <= 0 or self.ball.rect.right >= self.screen_width:
            self.ball.bounce('horizontal')
        if self.ball.rect.top <= 0:
            self.ball.bounce('vertical')
        
        # Ball collision with paddle
        if check_collision(self.ball, self.paddle):
            self.ball.bounce('vertical')
        
        # Ball collision with bricks
        for brick in self.bricks:
            if brick.active and check_collision(self.ball, brick):
                brick.destroy()
                self.ball.bounce('vertical')
                self.score.increment_bricks_destroyed()
                self.score.update(10)
                break
        
        # Check if ball fell below paddle (lose condition)
        if self.ball.rect.bottom > self.screen_height:
            # In a real game, this would trigger a lose condition
            # For now, we'll just stop the ball
            self.ball.speed_y = 0
            self.ball.speed_x = 0
    
    def _draw(self) -> None:
        """Render all game entities to the screen."""
        # Fill screen with black
        self.screen.fill((0, 0, 0))
        
        # Draw ball
        if self.ball:
            pygame.draw.circle(
                self.screen,
                (255, 255, 255),
                (self.ball.rect.centerx, self.ball.rect.centery),
                self.ball.radius
            )
        
        # Draw paddle
        if self.paddle:
            pygame.draw.rect(
                self.screen,
                (255, 255, 255),
                self.paddle.rect
            )
        
        # Draw bricks
        for brick in self.bricks:
            if brick.active:
                pygame.draw.rect(
                    self.screen,
                    brick.color,
                    brick.rect
                )
        
        # Draw score
        font = pygame.font.Font(None, 36)
        if self.score:
            score_text = font.render(f"Score: {self.score.get_score()}", True, (255, 255, 255))
            self.screen.blit(score_text, (10, 10))
        
        # Update display
        pygame.display.flip()
    
    def run(self) -> None:
        """
        Run the main game loop.
        
        This method initializes the game and continues running until
        the game is closed or ended by player action.
        """
        self.running = True
        clock = pygame.time.Clock()
        
        while self.running:
            self._handle_events()
            self._handle_input()
            self._update()
            self._draw()
            
            # Control game speed
            clock.tick(60)
        
        pygame.quit()