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
    Main game controller that orchestrates the Brick Breaker gameplay.
    
    This class handles the game loop, entity updates, collision detection,
    and game state management.
    """

    def __init__(self, screen_width: int = 800, screen_height: int = 600) -> None:
        """
        Initialize the game with default settings.
        
        Args:
            screen_width: Width of the game window (default: 800)
            screen_height: Height of the game window (default: 600)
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
        self.clock = pygame.time.Clock()
        
        # Initialize game entities
        self._initialize_game()

    def _initialize_game(self) -> None:
        """Initialize all game entities and set up the initial game state."""
        # Create ball
        ball_x = self.screen_width // 2
        ball_y = self.screen_height // 2
        self.ball = Ball(ball_x, ball_y)
        
        # Create paddle
        paddle_x = self.screen_width // 2
        paddle_y = self.screen_height - 50
        self.paddle = Paddle(paddle_x, paddle_y)
        
        # Create bricks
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
                self.bricks.append(Brick(x, y, brick_width, brick_height))
        
        # Create score tracker
        self.score = Score()
        self.score.set_total_bricks(len(self.bricks))

    def _handle_events(self) -> None:
        """Process Pygame events."""
        for event in pygame.event.get():
            if event.type == pygame.QUIT:
                self.running = False

    def _update_entities(self) -> None:
        """Update all game entities."""
        if self.ball is None or self.paddle is None:
            return
            
        # Move the ball
        self.ball.move()
        
        # Move the paddle (simple AI for demo purposes)
        # In a real implementation, this would be controlled by user input
        if self.paddle:
            # Move paddle towards the ball's x position
            if self.ball.x < self.paddle.x - 10:
                self.paddle.move(-1)
            elif self.ball.x > self.paddle.x + 10:
                self.paddle.move(1)
        
        # Handle wall collisions
        if self.ball.x - self.ball.radius <= 0 or self.ball.x + self.ball.radius >= self.screen_width:
            self.ball.bounce(horizontal=True)
        if self.ball.y - self.ball.radius <= 0:
            self.ball.bounce(vertical=True)
            
        # Handle paddle collision
        if self.ball and self.paddle and check_collision(self.ball, self.paddle):
            self.ball.bounce(vertical=True)
            
        # Handle brick collisions
        for brick in self.bricks:
            if not brick.destroyed and self.ball and check_collision(self.ball, brick):
                brick.destroy()
                self.ball.bounce(vertical=True)
                break  # Only handle one collision per frame
                
        # Check if ball is out of bounds (lose condition)
        if self.ball.y > self.screen_height:
            if self.score:
                self.score.set_game_lost()
            self.running = False
            
        # Update score
        if self.score:
            self.score.update(self.bricks)

    def _draw_entities(self) -> None:
        """Draw all game entities on the screen."""
        # Clear screen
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
            if not brick.destroyed:
                pygame.draw.rect(
                    self.screen,
                    (255, 0, 0),
                    brick.rect
                )
        
        # Draw score
        if self.score:
            font = pygame.font.Font(None, 36)
            score_text = font.render(f"Score: {self.score.get_score()}", True, (255, 255, 255))
            self.screen.blit(score_text, (10, 10))
            
            # Draw win/lose message
            if self.score.is_game_won():
                win_text = font.render("You Win!", True, (255, 255, 0))
                self.screen.blit(win_text, (self.screen_width//2 - 50, self.screen_height//2))
            elif self.score.is_game_lost():
                lose_text = font.render("Game Over!", True, (255, 0, 0))
                self.screen.blit(lose_text, (self.screen_width//2 - 70, self.screen_height//2))
        
        # Update display
        pygame.display.flip()

    def run(self) -> None:
        """
        Run the main game loop.
        
        This method initializes the game state and runs until the game is over.
        """
        self.running = True
        
        while self.running:
            self._handle_events()
            self._update_entities()
            self._draw_entities()
            
            # Control game speed
            self.clock.tick(60)
            
        # Clean up
        pygame.quit()