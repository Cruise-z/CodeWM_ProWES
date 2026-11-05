"""
Game orchestration module for the Brick Breaker game.

This module coordinates the game lifecycle, managing the main game loop
and coordinating interactions between game entities.
"""

import pygame
from typing import List, Tuple
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import check_collision
from .score import Score


class Game:
    """Orchestrates the Brick Breaker game lifecycle and interactions."""

    def __init__(self, screen_width: int = 800, screen_height: int = 600) -> None:
        """
        Initialize the game with default settings.

        Args:
            screen_width: Width of the game window
            screen_height: Height of the game window
        """
        # Initialize pygame
        pygame.init()
        
        # Game window settings
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Brick Breaker")
        
        # Game entities
        self.ball = Ball(400, 300, 5, 5)
        self.paddle = Paddle(350, 550, 100, 10)
        
        # Create bricks - 10 rows, 8 columns
        self.bricks: List[Brick] = []
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        start_x = (screen_width - (8 * (brick_width + brick_padding))) // 2
        
        for row in range(10):
            for col in range(8):
                x = start_x + col * (brick_width + brick_padding)
                y = 50 + row * (brick_height + brick_padding)
                self.bricks.append(Brick(x, y, brick_width, brick_height))
        
        # Game state
        self.score = Score()
        self.running = False
        
        # Clock for controlling frame rate
        self.clock = pygame.time.Clock()

    def run(self) -> None:
        """
        Run the main game loop.
        
        This method handles the game loop, event processing, updates, and rendering.
        """
        self.running = True
        
        while self.running:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    self.running = False
                    
            # Handle continuous key presses for paddle movement
            keys = pygame.key.get_pressed()
            if keys[pygame.K_LEFT]:
                self.paddle.move(-1)
            if keys[pygame.K_RIGHT]:
                self.paddle.move(1)
                
            # Update game state
            self._update()
            
            # Render everything
            self._render()
            
            # Control frame rate
            self.clock.tick(60)
        
        pygame.quit()

    def _update(self) -> None:
        """
        Update game state for the current frame.
        
        This includes moving entities, checking collisions, and updating the score.
        """
        # Move the ball
        self.ball.move()
        
        # Check collisions with walls (bounce off left/right walls)
        if self.ball.x <= 0 or self.ball.x >= self.screen_width:
            self.ball.bounce(horizontal=True)
        
        # Check collision with ceiling
        if self.ball.y <= 0:
            self.ball.bounce(vertical=True)
        
        # Check collision with paddle
        if check_collision(self.ball, self.paddle):
            self.ball.bounce(vertical=True)
        
        # Check collisions with bricks
        bricks_to_remove = []
        for brick in self.bricks:
            if brick.alive and check_collision(self.ball, brick):
                bricks_to_remove.append(brick)
                self.ball.bounce(vertical=True)
                self.score.update(10)
        
        # Remove destroyed bricks
        for brick in bricks_to_remove:
            brick.destroy()
        
        # Check if ball is out of bounds (player loses a life)
        if self.ball.y > self.screen_height:
            # In a full game, this would reset the ball or decrease lives
            # For simplicity in this basic implementation, we just reset the ball
            self.ball.x = self.screen_width // 2
            self.ball.y = self.screen_height // 2
            self.ball.dx = 5
            self.ball.dy = 5

    def _render(self) -> None:
        """
        Render all game elements to the screen.
        """
        # Fill the screen with black
        self.screen.fill((0, 0, 0))
        
        # Draw the ball
        pygame.draw.circle(self.screen, (255, 255, 255), 
                          (int(self.ball.x), int(self.ball.y)), 10)
        
        # Draw the paddle
        pygame.draw.rect(self.screen, (255, 255, 255), 
                        (self.paddle.x, self.paddle.y, self.paddle.width, self.paddle.height))
        
        # Draw the bricks
        for brick in self.bricks:
            if brick.alive:
                pygame.draw.rect(self.screen, (255, 0, 0), 
                               (brick.x, brick.y, brick.width, brick.height))
        
        # Draw the score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self.score.value}", True, (255, 255, 255))
        self.screen.blit(score_text, (10, 10))
        
        # Update the display
        pygame.display.flip()