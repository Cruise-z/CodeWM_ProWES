"""
Game lifecycle orchestration for the Brick Breaker game.

This module manages the main game loop, coordinates game entities,
and handles the overall game state and flow.
"""

import pygame
from typing import List, Optional
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import check_collision, handle_ball_brick_collision, handle_ball_paddle_collision
from .score import Score


class Game:
    """Main game class that orchestrates the Brick Breaker gameplay."""

    def __init__(self, screen_width: int = 800, screen_height: int = 600) -> None:
        """
        Initialize the game with default screen dimensions.

        Args:
            screen_width: Width of the game screen (default: 800)
            screen_height: Height of the game screen (default: 600)
        """
        self.screen_width = screen_width
        self.screen_height = screen_height
        
        # Initialize game entities
        self.ball = Ball(screen_width / 2, screen_height / 2)
        self.paddle = Paddle(screen_width / 2, screen_height - 50)
        
        # Create bricks - 8 rows of 10 bricks
        self.bricks: List[Brick] = []
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        start_x = (screen_width - (10 * (brick_width + brick_padding))) / 2
        
        for row in range(8):
            for col in range(10):
                x = start_x + col * (brick_width + brick_padding)
                y = 50 + row * (brick_height + brick_padding)
                # Alternate colors for visual appeal
                colors = [(255, 0, 0), (255, 165, 0), (255, 255, 0), 
                         (0, 255, 0), (0, 0, 255), (75, 0, 130)]
                color = colors[row % len(colors)]
                self.bricks.append(Brick(x, y, brick_width, brick_height, color))
        
        self.score = Score()

    def run(self) -> None:
        """
        Run the main game loop.
        
        Initializes pygame, handles events, updates game state,
        and renders the game until the user quits.
        """
        pygame.init()
        screen = pygame.display.set_mode((self.screen_width, self.screen_height))
        clock = pygame.time.Clock()
        running = True
        
        while running:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    running = False
            
            # Update game state
            self._update()
            
            # Render game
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
        
        # Move the paddle (simple AI - follows the ball)
        if self.ball.rect.centerx < self.paddle.rect.centerx:
            self.paddle.move('left', self.screen_width)
        elif self.ball.rect.centerx > self.paddle.rect.centerx:
            self.paddle.move('right', self.screen_width)
        
        # Check collisions
        # Ball with walls
        if self.ball.rect.left <= 0 or self.ball.rect.right >= self.screen_width:
            self.ball.bounce('horizontal')
        if self.ball.rect.top <= 0:
            self.ball.bounce('vertical')
        
        # Ball with paddle
        if check_collision(self.ball, self.paddle):
            handle_ball_paddle_collision(self.ball, self.paddle)
        
        # Ball with bricks
        for brick in self.bricks[:]:  # Iterate over a copy to allow removal
            if not brick.destroyed and check_collision(self.ball, brick):
                handle_ball_brick_collision(self.ball, brick)
                self.score.update(10)  # Add 10 points for each brick destroyed
        
        # Check if ball is out of bounds (loss condition)
        if self.ball.rect.top > self.screen_height:
            # In a real game, this would trigger a loss
            # For simplicity, we'll just reset the ball position
            self.ball.rect.x = self.screen_width / 2
            self.ball.rect.y = self.screen_height / 2
            self.ball.speed_x = 5.0
            self.ball.speed_y = -5.0

    def _render(self, screen: pygame.Surface) -> None:
        """
        Render the current game state to the screen.
        
        Args:
            screen: Pygame surface to draw on
        """
        # Fill the screen with black
        screen.fill((0, 0, 0))
        
        # Draw the ball
        pygame.draw.circle(screen, (255, 255, 255), 
                          (int(self.ball.rect.centerx), int(self.ball.rect.centery)), 
                          self.ball.radius)
        
        # Draw the paddle
        pygame.draw.rect(screen, (255, 255, 255), self.paddle.rect)
        
        # Draw the bricks
        for brick in self.bricks:
            if not brick.destroyed:
                pygame.draw.rect(screen, brick.color, brick.rect)
        
        # Draw the score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self.score.value}", True, (255, 255, 255))
        screen.blit(score_text, (10, 10))
        
        # Update the display
        pygame.display.flip()