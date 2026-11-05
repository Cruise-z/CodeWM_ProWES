"""
Game orchestration module for the Brick Breaker game.

This module coordinates the game lifecycle, managing the main game loop,
handling events, updating game state, and rendering the game elements.
"""

import pygame
from typing import List, Tuple
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import check_collision, resolve_ball_brick_collision, resolve_ball_paddle_collision
from .score import Score


class Game:
    """
    Main game class that orchestrates the Brick Breaker gameplay.
    
    This class manages the game loop, handles user input, updates game state,
    and coordinates interactions between game entities.
    """
    
    def __init__(self, width: int = 800, height: int = 600):
        """
        Initialize the game with default dimensions and create game entities.
        
        Args:
            width: Width of the game window
            height: Height of the game window
        """
        # Initialize Pygame
        pygame.init()
        
        # Game window setup
        self.width = width
        self.height = height
        self.screen = pygame.display.set_mode((width, height))
        pygame.display.set_caption("Brick Breaker")
        
        # Game entities
        self.ball = Ball(x=width // 2, y=height // 2, radius=10)
        self.paddle = Paddle(
            x=width // 2 - 50,
            y=height - 50,
            width=100,
            height=15,
            speed=8.0
        )
        
        # Create bricks
        self.bricks: List[Brick] = []
        self._create_bricks()
        
        # Game state
        self.score = Score()
        self.score.set_total_bricks(len(self.bricks))
        self.lives = 3
        self.running = False
        
    def _create_bricks(self) -> None:
        """Create a grid of bricks at the top of the screen."""
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        rows = 5
        cols = 10
        
        for row in range(rows):
            for col in range(cols):
                x = col * (brick_width + brick_padding) + brick_padding
                y = row * (brick_height + brick_padding) + brick_padding + 50
                brick = Brick(x=x, y=y, width=brick_width, height=brick_height, points=10)
                self.bricks.append(brick)
    
    def handle_events(self) -> None:
        """Handle pygame events such as key presses."""
        for event in pygame.event.get():
            if event.type == pygame.QUIT:
                self.running = False
                
    def update(self) -> None:
        """
        Update game state for one frame.
        
        Moves the ball, checks for collisions, updates score, and handles game over conditions.
        """
        # Move the ball
        self.ball.move()
        
        # Handle wall collisions
        if self.ball.x - self.ball.radius <= 0 or self.ball.x + self.ball.radius >= self.width:
            self.ball.bounce('horizontal')
        if self.ball.y - self.ball.radius <= 0:
            self.ball.bounce('vertical')
            
        # Handle paddle collision
        if check_collision(self.ball, self.paddle):
            resolve_ball_paddle_collision(self.ball, self.paddle)
            
        # Handle brick collisions
        for brick in self.bricks:
            if not brick.destroyed and check_collision(self.ball, brick):
                resolve_ball_brick_collision(self.ball, brick)
                self.score.update(brick.points)
                self.score.increment_bricks_destroyed()
                break  # Only process first collision per frame
                
        # Check if ball went below paddle (lose a life)
        if self.ball.y > self.height:
            self.lives -= 1
            if self.lives <= 0:
                self.running = False
            else:
                # Reset ball position
                self.ball.x = self.width // 2
                self.ball.y = self.height // 2
                self.ball.speed_x = 5.0
                self.ball.speed_y = 5.0
                
        # Check win condition
        if self.score.is_win():
            self.running = False
    
    def render(self) -> None:
        """Render all game elements to the screen."""
        # Fill the screen with black
        self.screen.fill((0, 0, 0))
        
        # Draw the ball
        pygame.draw.circle(
            self.screen,
            (255, 255, 255),
            (int(self.ball.x), int(self.ball.y)),
            int(self.ball.radius)
        )
        
        # Draw the paddle
        pygame.draw.rect(
            self.screen,
            (0, 255, 0),
            (int(self.paddle.x), int(self.paddle.y), int(self.paddle.width), int(self.paddle.height))
        )
        
        # Draw the bricks
        for brick in self.bricks:
            if not brick.destroyed:
                pygame.draw.rect(
                    self.screen,
                    (255, 0, 0),
                    (int(brick.x), int(brick.y), int(brick.width), int(brick.height))
                )
        
        # Draw score and lives
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self.score.value}", True, (255, 255, 255))
        lives_text = font.render(f"Lives: {self.lives}", True, (255, 255, 255))
        self.screen.blit(score_text, (10, 10))
        self.screen.blit(lives_text, (self.width - 120, 10))
        
        # Update the display
        pygame.display.flip()
    
    def run(self) -> None:
        """
        Run the main game loop.
        
        This method controls the game flow, handling events, updating state,
        and rendering graphics until the game ends.
        """
        self.running = True
        clock = pygame.time.Clock()
        
        while self.running:
            self.handle_events()
            self.update()
            self.render()
            clock.tick(60)  # Cap at 60 FPS
            
        pygame.quit()