"""
Game lifecycle orchestration for the Brick Breaker game.

This module manages the main game loop, initializing game entities and
coordinating their interactions according to the game rules.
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
    
    This class manages the game state, including the ball, paddle, bricks,
    and score, and controls the main game loop.
    """

    def __init__(self, width: int = 800, height: int = 600) -> None:
        """
        Initialize the game with default dimensions.
        
        Args:
            width: Width of the game window (default: 800)
            height: Height of the game window (default: 600)
        """
        self.width: int = width
        self.height: int = height
        
        # Initialize game entities
        self.ball: Ball = Ball(width // 2, height // 2, 5, 5)
        self.paddle: Paddle = Paddle(width // 2 - 40, height - 30, 80, 10)
        
        # Create bricks (5 rows, 10 columns)
        self.bricks: List[Brick] = []
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        start_x = (width - (10 * (brick_width + brick_padding) - brick_padding)) // 2
        start_y = 50
        
        for row in range(5):
            for col in range(10):
                x = start_x + col * (brick_width + brick_padding)
                y = start_y + row * (brick_height + brick_padding)
                self.bricks.append(Brick(x, y, brick_width, brick_height))
        
        # Initialize score
        self.score: Score = Score()
        self.score.max_bricks = len(self.bricks)
        
        # Game state
        self.running: bool = False

    def run(self) -> None:
        """
        Run the main game loop.
        
        Initializes pygame, handles events, updates game state, and renders
        the game until the user quits.
        """
        pygame.init()
        screen = pygame.display.set_mode((self.width, self.height))
        clock = pygame.time.Clock()
        pygame.display.set_caption("Brick Breaker")
        
        self.running = True
        
        while self.running:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    self.running = False
            
            # Update game state
            self._update()
            
            # Render everything
            self._render(screen)
            
            # Control game speed
            clock.tick(60)
        
        pygame.quit()

    def _update(self) -> None:
        """
        Update the game state for one frame.
        
        Handles ball movement, collision detection, and game logic.
        """
        # Move the ball
        self.ball.move()
        
        # Handle wall collisions
        if self.ball.x <= self.ball.radius or self.ball.x >= self.width - self.ball.radius:
            self.ball.bounce(horizontal=True)
        if self.ball.y <= self.ball.radius:
            self.ball.bounce(vertical=True)
        
        # Handle paddle collision
        if check_collision(self.ball, self.paddle):
            self.ball.bounce(vertical=True)
        
        # Handle brick collisions
        for brick in self.bricks[:]:  # Iterate over a copy to allow removal
            if check_collision(self.ball, brick) and brick.exists:
                brick.destroy()
                self.score.brick_destroyed()
                self.ball.bounce(vertical=True)
                break  # Only handle one collision per frame
        
        # Check if ball went below paddle (lose condition)
        if self.ball.y > self.height:
            # In a full implementation, this would trigger a loss
            # For now, we just reset the ball position
            self.ball.x = self.width // 2
            self.ball.y = self.height // 2
            self.ball.dx = 5
            self.ball.dy = 5
        
        # Check win condition
        if self.score.is_win():
            # In a full implementation, this would show a win message
            # For now, we just stop the game
            self.running = False

    def _render(self, screen) -> None:
        """
        Render the current game state to the screen.
        
        Args:
            screen: Pygame surface to draw on
        """
        # Clear screen
        screen.fill((0, 0, 0))
        
        # Draw ball
        pygame.draw.circle(screen, (255, 255, 255), (int(self.ball.x), int(self.ball.y)), self.ball.radius)
        
        # Draw paddle
        pygame.draw.rect(screen, (255, 255, 255), 
                        (int(self.paddle.x), int(self.paddle.y), 
                         int(self.paddle.width), int(self.paddle.height)))
        
        # Draw bricks
        for brick in self.bricks:
            if brick.exists:
                pygame.draw.rect(screen, (255, 0, 0), 
                               (int(brick.x), int(brick.y), 
                                int(brick.width), int(brick.height)))
        
        # Draw score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self.score.value}", True, (255, 255, 255))
        screen.blit(score_text, (10, 10))
        
        # Update display
        pygame.display.flip()