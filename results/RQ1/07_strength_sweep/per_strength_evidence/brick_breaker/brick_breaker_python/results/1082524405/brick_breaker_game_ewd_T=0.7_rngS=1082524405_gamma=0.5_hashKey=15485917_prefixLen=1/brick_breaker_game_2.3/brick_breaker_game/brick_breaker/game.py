"""
Game lifecycle orchestration for the brick breaker game.

This module manages the main game loop, coordinating the ball, paddle,
bricks, and score systems to create a complete gameplay experience.
"""

import pygame
from typing import List, Tuple
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import check_collision
from .score import Score


class Game:
    """
    Main game class that orchestrates the brick breaker gameplay.
    
    This class manages the game loop, handles user input, updates game state,
    and renders the game elements.
    """

    def __init__(self, screen_width: int = 800, screen_height: int = 600) -> None:
        """
        Initialize the game with default screen dimensions.
        
        Args:
            screen_width: Width of the game screen
            screen_height: Height of the game screen
        """
        self.screen_width = screen_width
        self.screen_height = screen_height
        
        # Initialize game entities
        self.ball = Ball(screen_width // 2, screen_height // 2, 5, 5)
        self.paddle = Paddle(screen_width // 2 - 40, screen_height - 30, 80, 10)
        
        # Create bricks - 10 rows of 8 bricks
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
        
        self.score = Score()
        
        # Game state
        self.running = False
        self.clock = pygame.time.Clock()

    def run(self) -> None:
        """
        Run the main game loop.
        
        This method initializes pygame, handles events, updates game state,
        and renders the game until the user closes the window.
        """
        pygame.init()
        screen = pygame.display.set_mode((self.screen_width, self.screen_height))
        pygame.display.set_caption("Brick Breaker")
        
        self.running = True
        
        while self.running:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    self.running = False
            
            # Handle continuous key presses
            keys = pygame.key.get_pressed()
            if keys[pygame.K_LEFT]:
                self.paddle.move(-self.paddle.speed)
            if keys[pygame.K_RIGHT]:
                self.paddle.move(self.paddle.speed)
            
            # Keep paddle within screen bounds
            if self.paddle.x < 0:
                self.paddle.x = 0
            if self.paddle.x + self.paddle.width > self.screen_width:
                self.paddle.x = self.screen_width - self.paddle.width
            
            # Update game state
            self._update()
            
            # Render everything
            screen.fill((0, 0, 0))  # Clear screen with black
            self._render(screen)
            pygame.display.flip()
            
            # Control game speed
            self.clock.tick(60)
        
        pygame.quit()

    def _update(self) -> None:
        """
        Update the game state for one frame.
        
        This method handles ball movement, collision detection,
        and game logic updates.
        """
        # Move the ball
        self.ball.move()
        
        # Check wall collisions
        if self.ball.x - self.ball.radius <= 0 or self.ball.x + self.ball.radius >= self.screen_width:
            self.ball.bounce(horizontal=True)
        if self.ball.y - self.ball.radius <= 0:
            self.ball.bounce(vertical=True)
        
        # Check if ball falls below paddle (lose condition)
        if self.ball.y - self.ball.radius > self.screen_height:
            # Reset ball position for demo purposes
            self.ball.x = self.screen_width // 2
            self.ball.y = self.screen_height // 2
            self.ball.dx = 5
            self.ball.dy = 5
        
        # Check paddle collision
        if check_collision(self.ball, self.paddle):
            self.ball.bounce(vertical=True)
        
        # Check brick collisions
        for brick in self.bricks[:]:  # Create a copy to avoid modification during iteration
            if brick.is_alive and check_collision(self.ball, brick):
                brick.destroy()
                self.ball.bounce(vertical=True)
                self.score.update(1)
                break  # Only handle one collision per frame

    def _render(self, screen: pygame.Surface) -> None:
        """
        Render all game elements to the screen.
        
        Args:
            screen: Pygame surface to draw on
        """
        # Draw paddle
        pygame.draw.rect(screen, (255, 255, 255), 
                        (self.paddle.x, self.paddle.y, self.paddle.width, self.paddle.height))
        
        # Draw ball
        pygame.draw.circle(screen, (255, 255, 255), 
                          (int(self.ball.x), int(self.ball.y)), self.ball.radius)
        
        # Draw bricks
        for brick in self.bricks:
            if brick.is_alive:
                pygame.draw.rect(screen, (255, 0, 0), 
                               (brick.x, brick.y, brick.width, brick.height))
        
        # Draw score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self.score.value}", True, (255, 255, 255))
        screen.blit(score_text, (10, 10))