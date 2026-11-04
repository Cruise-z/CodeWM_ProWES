"""
Game lifecycle orchestration for the Brick Breaker game.

This module contains the main Game class that orchestrates the game's
lifecycle, including initialization, main loop execution, and cleanup.
"""

import pygame
from typing import List, Optional
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import check_collision, handle_ball_paddle_collision, handle_ball_brick_collision
from .score import Score


class Game:
    """
    Main game class that orchestrates the Brick Breaker game lifecycle.
    
    This class manages the game state, including the ball, paddle, bricks,
    collision detection, and scoring system.
    """

    def __init__(self, width: int = 800, height: int = 600) -> None:
        """
        Initialize the game with default dimensions.
        
        Args:
            width: Width of the game window
            height: Height of the game window
        """
        self.width: int = width
        self.height: int = height
        
        # Initialize Pygame
        pygame.init()
        
        # Create the game window
        self.screen = pygame.display.set_mode((width, height))
        pygame.display.set_caption("Brick Breaker")
        
        # Create game entities
        self.ball: Ball = Ball(width // 2, height // 2, 5, -5)
        self.paddle: Paddle = Paddle(width // 2 - 50, height - 30, 100, 20)
        
        # Create bricks
        self.bricks: List[Brick] = []
        self._create_bricks()
        
        # Initialize score
        self.score: Score = Score()
        
        # Game state
        self.running: bool = True
        self.clock = pygame.time.Clock()

    def _create_bricks(self) -> None:
        """Create the initial set of bricks."""
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        rows = 5
        cols = 10
        
        for row in range(rows):
            for col in range(cols):
                x = col * (brick_width + brick_padding) + brick_padding
                y = row * (brick_height + brick_padding) + brick_padding + 50
                brick = Brick(x, y, brick_width, brick_height, 10)
                self.bricks.append(brick)

    def _handle_events(self) -> None:
        """Handle Pygame events."""
        for event in pygame.event.get():
            if event.type == pygame.QUIT:
                self.running = False

    def _update(self) -> None:
        """Update game state."""
        # Move the ball
        self.ball.move()
        
        # Handle wall collisions
        if self.ball.x <= 0 or self.ball.x >= self.width:
            self.ball.bounce(horizontal=True)
        if self.ball.y <= 0:
            self.ball.bounce(vertical=True)
            
        # Handle paddle collision
        if check_collision(self.ball, self.paddle):
            handle_ball_paddle_collision(self.ball, self.paddle)
            
        # Handle brick collisions
        for brick in self.bricks[:]:  # Iterate over a copy to allow removal
            if not brick.destroyed and check_collision(self.ball, brick):
                handle_ball_brick_collision(self.ball, brick)
                self.score.update(brick.points)
                
        # Check if ball is out of bounds (lose condition)
        if self.ball.y > self.height:
            self.running = False
            
        # Check win condition
        if all(brick.destroyed for brick in self.bricks):
            self.running = False

    def _draw(self) -> None:
        """Draw all game elements."""
        # Clear screen
        self.screen.fill((0, 0, 0))
        
        # Draw ball
        pygame.draw.circle(
            self.screen, 
            (255, 255, 255), 
            (int(self.ball.x), int(self.ball.y)), 
            self.ball.radius
        )
        
        # Draw paddle
        pygame.draw.rect(
            self.screen,
            (255, 255, 255),
            (int(self.paddle.x), int(self.paddle.y), self.paddle.width, self.paddle.height)
        )
        
        # Draw bricks
        for brick in self.bricks:
            if not brick.destroyed:
                pygame.draw.rect(
                    self.screen,
                    (255, 0, 0),
                    (int(brick.x), int(brick.y), brick.width, brick.height)
                )
        
        # Draw score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self.score.get_points()}", True, (255, 255, 255))
        self.screen.blit(score_text, (10, 10))
        
        # Update display
        pygame.display.flip()

    def run(self) -> None:
        """
        Run the main game loop.
        
        This method controls the game's execution flow,
        handling events, updating game state, and rendering graphics.
        """
        while self.running:
            self._handle_events()
            self._update()
            self._draw()
            self.clock.tick(60)
        
        # Clean up Pygame
        pygame.quit()