"""
Game lifecycle orchestration for the Brick Breaker game.

This module manages the main game loop, coordinates game entities,
and implements the core game logic including collision handling
and scoring updates.
"""

import pygame
from typing import List, Tuple
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import (
    ball_paddle_collision,
    ball_brick_collision,
    ball_wall_collision
)
from .score import Score


class Game:
    """
    Main game class that orchestrates the Brick Breaker gameplay.
    
    This class manages the game loop, entity positions, collision detection,
    and score tracking.
    """

    def __init__(self, screen_width: float = 800.0, screen_height: float = 600.0):
        """
        Initialize the game with default settings.
        
        Args:
            screen_width: Width of the game screen (default: 800.0)
            screen_height: Height of the game screen (default: 600.0)
        """
        self.screen_width = screen_width
        self.screen_height = screen_height
        
        # Initialize game entities
        self.ball = Ball(
            x=screen_width / 2,
            y=screen_height / 2,
            radius=10.0,
            speed_x=5.0,
            speed_y=-5.0
        )
        
        self.paddle = Paddle(
            x=screen_width / 2 - 40.0,
            y=screen_height - 30.0,
            width=80.0,
            height=10.0,
            speed=8.0
        )
        
        # Create bricks - 8 rows of 10 bricks
        self.bricks: List[Brick] = []
        brick_width = 75.0
        brick_height = 20.0
        brick_padding = 5.0
        start_x = (screen_width - (10 * (brick_width + brick_padding))) / 2
        start_y = 50.0
        
        for row in range(8):
            for col in range(10):
                x = start_x + col * (brick_width + brick_padding)
                y = start_y + row * (brick_height + brick_padding)
                # Different colors for different rows (simplified)
                points = 10 + (row * 5)
                self.bricks.append(Brick(x, y, brick_width, brick_height, points))
        
        # Initialize score tracker
        self.score = Score(lives=3)
        self.score.set_total_bricks(len(self.bricks))
        
        # Game state
        self.running = False

    def run(self) -> str:
        """
        Run the main game loop.
        
        Returns:
            str: A message indicating the game has ended.
        """
        pygame.init()
        screen = pygame.display.set_mode((int(self.screen_width), int(self.screen_height)))
        pygame.display.set_caption("Brick Breaker")
        clock = pygame.time.Clock()
        
        self.running = True
        
        while self.running:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    self.running = False
                elif event.type == pygame.KEYDOWN:
                    if event.key == pygame.K_ESCAPE:
                        self.running = False
            
            # Handle continuous key presses for paddle movement
            keys = pygame.key.get_pressed()
            if keys[pygame.K_LEFT]:
                self.paddle.move('left', self.screen_width)
            if keys[pygame.K_RIGHT]:
                self.paddle.move('right', self.screen_width)
            
            # Update game state
            self.update()
            
            # Draw everything
            screen.fill((0, 0, 0))  # Clear screen with black
            self.draw(screen)
            
            pygame.display.flip()
            clock.tick(60)  # 60 FPS
        
        pygame.quit()
        return "Game ended"

    def update(self) -> None:
        """
        Update the game state for one frame.
        
        This includes moving the ball, checking collisions,
        updating scores, and handling game over conditions.
        """
        # Move the ball
        self.ball.move()
        
        # Check wall collisions
        wall_collisions = ball_wall_collision(
            self.ball, 
            self.screen_width, 
            self.screen_height
        )
        
        # Handle wall bounces
        if wall_collisions['left'] or wall_collisions['right']:
            self.ball.bounce('horizontal')
        if wall_collisions['top']:
            self.ball.bounce('vertical')
        if wall_collisions['bottom']:
            # Ball lost - decrease lives
            self.score.lose_life()
            # Reset ball position
            self.ball.x = self.screen_width / 2
            self.ball.y = self.screen_height / 2
            self.ball.speed_x = 5.0
            self.ball.speed_y = -5.0
        
        # Check paddle collision
        if ball_paddle_collision(self.ball, self.paddle):
            self.ball.bounce('vertical')
        
        # Check brick collisions
        for brick in self.bricks:
            if not brick.destroyed and ball_brick_collision(self.ball, brick):
                brick.destroy()
                self.ball.bounce('vertical')
                self.score.update(self.bricks)
                break  # Only handle one collision per frame for simplicity
        
        # Update score
        self.score.update(self.bricks)
        
        # Check win/lose conditions
        if self.score.is_win():
            self.running = False
        elif self.score.is_lose():
            self.running = False

    def draw(self, screen) -> None:
        """
        Draw all game entities on the screen.
        
        Args:
            screen: Pygame surface to draw on
        """
        # Draw ball
        pygame.draw.circle(
            screen, 
            (255, 255, 255), 
            (int(self.ball.x), int(self.ball.y)), 
            int(self.ball.radius)
        )
        
        # Draw paddle
        pygame.draw.rect(
            screen, 
            (0, 255, 0), 
            (int(self.paddle.x), int(self.paddle.y), int(self.paddle.width), int(self.paddle.height))
        )
        
        # Draw bricks
        for brick in self.bricks:
            if not brick.destroyed:
                pygame.draw.rect(
                    screen, 
                    (255, 0, 0), 
                    (int(brick.x), int(brick.y), int(brick.width), int(brick.height))
                )
        
        # Draw score and lives
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self.score.get_score()}", True, (255, 255, 255))
        lives_text = font.render(f"Lives: {self.score.get_lives()}", True, (255, 255, 255))
        screen.blit(score_text, (10, 10))
        screen.blit(lives_text, (10, 50))