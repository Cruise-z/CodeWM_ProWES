"""
Game orchestration module for the Brick Breaker game.

This module manages the overall game lifecycle, including initializing
game components, running the main game loop, and handling game states.
"""

import pygame
from typing import List, Tuple
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import check_collision, calculate_bounce_direction
from .score import Score


class Game:
    """
    Main game class that orchestrates the Brick Breaker game.
    
    This class handles the initialization of game components, the main game loop,
    and the coordination of game events such as collisions and scoring.
    """

    def __init__(self, screen_width: int = 800, screen_height: int = 600):
        """
        Initialize the Game with screen dimensions and create game components.
        
        Args:
            screen_width (int): Width of the game screen (default: 800).
            screen_height (int): Height of the game screen (default: 600).
        """
        # Screen setup
        self.screen_width = screen_width
        self.screen_height = screen_height
        
        # Create game components
        self.ball = Ball(
            x=screen_width // 2,
            y=screen_height // 2
        )
        
        self.paddle = Paddle(
            x=screen_width // 2 - 40,
            y=screen_height - 30
        )
        
        # Create bricks - 8 rows, 10 columns
        self.bricks: List[Brick] = []
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        start_x = (screen_width - (10 * (brick_width + brick_padding))) // 2
        start_y = 50
        
        for row in range(8):
            for col in range(10):
                brick_x = start_x + col * (brick_width + brick_padding)
                brick_y = start_y + row * (brick_height + brick_padding)
                # Alternate colors for visual appeal
                color = (
                    255 if row % 2 == 0 else 0,
                    0 if row % 3 == 0 else 255,
                    0 if row % 5 == 0 else 0
                )
                self.bricks.append(Brick(brick_x, brick_y, brick_width, brick_height, color))
        
        self.score = Score()

    def run(self) -> None:
        """
        Run the main game loop.
        
        This method initializes pygame, handles events, updates game state,
        and renders the game components until the game ends.
        """
        pygame.init()
        
        # Create the screen
        screen = pygame.display.set_mode((self.screen_width, self.screen_height))
        pygame.display.set_caption("Brick Breaker")
        
        # Create clock for controlling frame rate
        clock = pygame.time.Clock()
        
        # Game loop
        running = True
        while running:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    running = False
            
            # Get pressed keys for continuous input
            keys = pygame.key.get_pressed()
            
            # Move paddle based on key presses
            if keys[pygame.K_LEFT]:
                self.paddle.move('left', self.screen_width)
            if keys[pygame.K_RIGHT]:
                self.paddle.move('right', self.screen_width)
            
            # Update ball position
            self.ball.move()
            
            # Ball collision with walls
            if self.ball.x - self.ball.radius <= 0 or self.ball.x + self.ball.radius >= self.screen_width:
                self.ball.bounce('horizontal')
            if self.ball.y - self.ball.radius <= 0:
                self.ball.bounce('vertical')
            
            # Ball collision with paddle
            if check_collision(self.ball.rect, self.paddle.rect):
                bounce_direction = calculate_bounce_direction(self.ball.rect, self.paddle.rect)
                self.ball.bounce(bounce_direction)
            
            # Ball collision with bricks
            for brick in self.bricks[:]:  # Create a copy to safely remove during iteration
                if not brick.destroyed and check_collision(self.ball.rect, brick.rect):
                    brick.destroy()
                    self.score.update(10)
                    bounce_direction = calculate_bounce_direction(self.ball.rect, brick.rect)
                    self.ball.bounce(bounce_direction)
            
            # Check if ball fell below paddle (game over condition)
            if self.ball.y > self.screen_height:
                # Game over logic would go here
                pass
            
            # Drawing
            screen.fill((0, 0, 0))  # Clear screen with black
            
            # Draw ball
            pygame.draw.circle(screen, (255, 255, 255), 
                              (int(self.ball.x), int(self.ball.y)), 
                              self.ball.radius)
            
            # Draw paddle
            pygame.draw.rect(screen, (255, 255, 255), self.paddle.rect)
            
            # Draw bricks
            for brick in self.bricks:
                if not brick.destroyed:
                    pygame.draw.rect(screen, brick.color, brick.rect)
            
            # Draw score
            font = pygame.font.Font(None, 36)
            score_text = font.render(f"Score: {self.score.value}", True, (255, 255, 255))
            screen.blit(score_text, (10, 10))
            
            # Update display
            pygame.display.flip()
            
            # Control frame rate
            clock.tick(60)
        
        pygame.quit()