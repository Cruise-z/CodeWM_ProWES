"""Game orchestration module for the Brick Breaker game."""

import pygame
from typing import List, Optional
from brick_breaker.ball import Ball
from brick_breaker.paddle import Paddle
from brick_breaker.brick import Brick
from brick_breaker.collision import check_collision, handle_ball_collision
from brick_breaker.score import Score


class Game:
    """Orchestrates the game loop and manages game entities.
    
    Attributes:
        screen_width (int): The width of the game screen.
        screen_height (int): The height of the game screen.
        ball (Ball): The game ball.
        paddle (Paddle): The player's paddle.
        bricks (List[Brick]): The list of bricks in the game.
        score (Score): The score tracker.
        running (bool): Whether the game is currently running.
    """

    def __init__(self, screen_width: int = 800, screen_height: int = 600) -> None:
        """Initialize the game with default settings.
        
        Args:
            screen_width (int): The width of the game screen.
            screen_height (int): The height of the game screen.
        """
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.ball = Ball(screen_width // 2, screen_height // 2)
        self.paddle = Paddle(screen_width // 2, screen_height - 50)
        self.bricks = self._create_bricks()
        self.score = Score(self.bricks)
        self.running = False

    def _create_bricks(self) -> List[Brick]:
        """Create a grid of bricks for the game.
        
        Returns:
            List[Brick]: A list of Brick objects.
        """
        bricks = []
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
                bricks.append(brick)
                
        return bricks

    def run(self) -> None:
        """Run the main game loop."""
        pygame.init()
        screen = pygame.display.set_mode((self.screen_width, self.screen_height))
        pygame.display.set_caption("Brick Breaker")
        clock = pygame.time.Clock()
        
        self.running = True
        while self.running:
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    self.running = False
                    
            # Handle paddle movement
            keys = pygame.key.get_pressed()
            if keys[pygame.K_LEFT]:
                self.paddle.move('left', self.screen_width)
            if keys[pygame.K_RIGHT]:
                self.paddle.move('right', self.screen_width)
                
            # Move the ball
            self.ball.move()
            
            # Check collisions
            # Wall collisions
            if self.ball.rect.left <= 0 or self.ball.rect.right >= self.screen_width:
                self.ball.bounce('horizontal')
            if self.ball.rect.top <= 0:
                self.ball.bounce('vertical')
                
            # Paddle collision
            if check_collision(self.ball, self.paddle):
                handle_ball_collision(self.ball, self.paddle)
                
            # Brick collisions
            for brick in self.bricks:
                if check_collision(self.ball, brick):
                    handle_ball_collision(self.ball, brick)
                    self.score.update(brick)
                    break  # Only process one collision per frame
                    
            # Check win condition
            if self.score.is_win():
                self.running = False
                
            # Draw everything
            screen.fill((0, 0, 0))
            pygame.draw.rect(screen, (255, 255, 255), self.paddle.rect)
            pygame.draw.circle(screen, (255, 255, 255), 
                              (self.ball.rect.centerx, self.ball.rect.centery), 
                              self.ball.rect.width // 2)
            
            for brick in self.bricks:
                if not brick.destroyed:
                    pygame.draw.rect(screen, brick.color, brick.rect)
                    
            pygame.display.flip()
            clock.tick(60)
            
        pygame.quit()