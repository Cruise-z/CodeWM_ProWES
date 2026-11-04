"""
Game lifecycle orchestration for the brick breaker game.

This module manages the main game loop, initializes game entities,
and coordinates the interaction between game components.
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
    Main game class that orchestrates the brick breaker gameplay.
    
    This class manages the game loop, initializes game objects,
    and handles the coordination between different game components.
    """

    def __init__(self, screen_width: int = 800, screen_height: int = 600) -> None:
        """
        Initialize the game with default screen dimensions.
        
        Args:
            screen_width: Width of the game screen (default: 800)
            screen_height: Height of the game screen (default: 600)
        """
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.screen = None
        self.clock = None
        
        # Initialize game entities
        self.ball = None
        self.paddle = None
        self.bricks = []
        self.score = None
        
        # Game state
        self.running = False
        
    def initialize_game_objects(self) -> None:
        """Initialize all game objects including ball, paddle, bricks, and score."""
        # Initialize ball
        ball_radius = 10
        self.ball = Ball(
            x=self.screen_width // 2,
            y=self.screen_height - 50,
            radius=ball_radius,
            speed_x=5.0,
            speed_y=-5.0
        )
        
        # Initialize paddle
        paddle_width = 100
        paddle_height = 15
        self.paddle = Paddle(
            x=(self.screen_width - paddle_width) // 2,
            y=self.screen_height - 30,
            width=paddle_width,
            height=paddle_height,
            speed=8.0
        )
        
        # Initialize bricks
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        bricks_per_row = self.screen_width // (brick_width + brick_padding)
        brick_rows = 5
        
        self.bricks.clear()
        
        for row in range(brick_rows):
            for col in range(bricks_per_row):
                brick_x = col * (brick_width + brick_padding) + brick_padding
                brick_y = row * (brick_height + brick_padding) + 50
                brick = Brick(brick_x, brick_y, brick_width, brick_height, 10)
                self.bricks.append(brick)
                
        # Initialize score
        self.score = Score()
        self.score.set_total_bricks(len(self.bricks))
        
    def run(self) -> None:
        """
        Run the main game loop.
        
        Initializes the pygame environment, sets up game objects,
        and manages the game execution cycle.
        """
        pygame.init()
        self.screen = pygame.display.set_mode((self.screen_width, self.screen_height))
        pygame.display.set_caption("Brick Breaker")
        self.clock = pygame.time.Clock()
        
        self.initialize_game_objects()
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
                
            # Keep paddle within screen bounds
            paddle_bounds = self.paddle.get_bounds()
            if paddle_bounds[0] < 0:
                self.paddle.set_position(0, self.paddle.y)
            elif paddle_bounds[2] > self.screen_width:
                self.paddle.set_position(self.screen_width - self.paddle.width, self.paddle.y)
                
            # Move the ball
            self.ball.move()
            
            # Ball collision with walls
            ball_bounds = self.ball.get_bounds()
            if ball_bounds[0] <= 0 or ball_bounds[2] >= self.screen_width:
                self.ball.bounce(horizontal=True)
            if ball_bounds[1] <= 0:
                self.ball.bounce(vertical=True)
                
            # Ball collision with paddle
            if check_collision(self.ball, self.paddle):
                self.ball.bounce(vertical=True)
                
            # Ball collision with bricks
            for brick in self.bricks:
                if not brick.is_destroyed() and check_collision(self.ball, brick):
                    brick.destroy()
                    self.ball.bounce(vertical=True)
                    break  # Only collide with one brick at a time
                    
            # Update score
            self.score.update(self.bricks)
            
            # Check win condition
            if self.score.is_winner():
                print("Congratulations! You've won!")
                self.running = False
                
            # Draw everything
            self.screen.fill((0, 0, 0))  # Clear screen with black
            
            # Draw ball
            pygame.draw.circle(
                self.screen,
                (255, 255, 255),
                (int(self.ball.x), int(self.ball.y)),
                int(self.ball.radius)
            )
            
            # Draw paddle
            paddle_bounds = self.paddle.get_bounds()
            pygame.draw.rect(
                self.screen,
                (255, 255, 255),
                (
                    int(paddle_bounds[0]),
                    int(paddle_bounds[1]),
                    int(paddle_bounds[2] - paddle_bounds[0]),
                    int(paddle_bounds[3] - paddle_bounds[1])
                )
            )
            
            # Draw bricks
            for brick in self.bricks:
                if not brick.is_destroyed():
                    brick_bounds = brick.get_bounds()
                    pygame.draw.rect(
                        self.screen,
                        (255, 0, 0),
                        (
                            int(brick_bounds[0]),
                            int(brick_bounds[1]),
                            int(brick_bounds[2] - brick_bounds[0]),
                            int(brick_bounds[3] - brick_bounds[1])
                        )
                    )
                    
            # Draw score
            font = pygame.font.Font(None, 36)
            score_text = font.render(f"Score: {self.score.get_score()}", True, (255, 255, 255))
            self.screen.blit(score_text, (10, 10))
            
            # Update display
            pygame.display.flip()
            
            # Control game speed
            self.clock.tick(60)
            
        pygame.quit()