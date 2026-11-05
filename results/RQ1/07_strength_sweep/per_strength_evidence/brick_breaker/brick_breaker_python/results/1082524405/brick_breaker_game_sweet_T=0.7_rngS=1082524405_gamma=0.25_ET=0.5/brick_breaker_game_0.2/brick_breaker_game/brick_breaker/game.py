"""
Game lifecycle orchestration for the Brick Breaker game.

This module manages the main game loop, coordinating the ball, paddle,
bricks, and score systems to create a complete gaming experience.
"""

import pygame
from typing import List, Tuple
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import check_collision, get_collision_direction
from .score import Score


class Game:
    """
    Main game class that orchestrates the Brick Breaker gameplay.
    
    This class manages the game state, updates game entities, and handles
    the main game loop.
    """

    def __init__(self, screen_width: float = 800.0, screen_height: float = 600.0):
        """
        Initialize the game with default settings.
        
        Args:
            screen_width (float): Width of the game screen, defaults to 800.0
            screen_height (float): Height of the game screen, defaults to 600.0
        """
        # Initialize pygame
        pygame.init()
        
        # Screen setup
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.screen = pygame.display.set_mode((int(screen_width), int(screen_height)))
        pygame.display.set_caption("Brick Breaker")
        
        # Game entities
        self.ball = Ball(screen_width / 2, screen_height / 2)
        self.paddle = Paddle(screen_width / 2 - 40, screen_height - 30)
        
        # Create bricks in a grid pattern
        self.bricks: List[Brick] = []
        brick_width = 75.0
        brick_height = 20.0
        brick_padding = 5.0
        rows = 5
        cols = 10
        
        for row in range(rows):
            for col in range(cols):
                x = col * (brick_width + brick_padding) + brick_padding
                y = row * (brick_height + brick_padding) + brick_padding + 50
                self.bricks.append(Brick(x, y, brick_width, brick_height))
        
        # Game state
        self.score = Score()
        self.running = True
        self.clock = pygame.time.Clock()
        
    def handle_events(self) -> None:
        """
        Handle pygame events including quit and keyboard input.
        """
        for event in pygame.event.get():
            if event.type == pygame.QUIT:
                self.running = False
                
        # Handle continuous key presses for paddle movement
        keys = pygame.key.get_pressed()
        if keys[pygame.K_LEFT]:
            self.paddle.move('left', self.screen_width)
        if keys[pygame.K_RIGHT]:
            self.paddle.move('right', self.screen_width)
            
    def update(self) -> None:
        """
        Update game state including ball movement and collision detection.
        """
        # Move the ball
        self.ball.move()
        
        # Check for collisions with walls
        if self.ball.x - self.ball.radius <= 0 or self.ball.x + self.ball.radius >= self.screen_width:
            self.ball.bounce('horizontal')
        if self.ball.y - self.ball.radius <= 0:
            self.ball.bounce('vertical')
            
        # Check for collision with paddle
        ball_rect = self.ball.get_rect()
        paddle_rect = self.paddle.get_rect()
        
        if check_collision(ball_rect, paddle_rect):
            collision_dir = get_collision_direction(ball_rect, paddle_rect)
            self.ball.bounce(collision_dir)
            
        # Check for collisions with bricks
        for brick in self.bricks:
            if not brick.destroyed:
                brick_rect = brick.get_rect()
                if check_collision(ball_rect, brick_rect):
                    brick.destroy()
                    collision_dir = get_collision_direction(ball_rect, brick_rect)
                    self.ball.bounce(collision_dir)
                    break  # Only process one collision per frame
                    
        # Update score
        self.score.update(self.bricks)
        
        # Check win condition
        if self.score.is_win(self.bricks):
            self.running = False
            
        # Check lose condition
        if self.score.is_loss(self.bricks, self.ball.y, self.screen_height):
            self.running = False
            
    def render(self) -> None:
        """
        Render all game objects to the screen.
        """
        # Fill screen with black
        self.screen.fill((0, 0, 0))
        
        # Draw ball
        pygame.draw.circle(
            self.screen,
            (255, 255, 255),
            (int(self.ball.x), int(self.ball.y)),
            int(self.ball.radius)
        )
        
        # Draw paddle
        pygame.draw.rect(
            self.screen,
            (0, 255, 0),
            (
                int(self.paddle.x),
                int(self.paddle.y),
                int(self.paddle.width),
                int(self.paddle.height)
            )
        )
        
        # Draw bricks
        for brick in self.bricks:
            if not brick.destroyed:
                pygame.draw.rect(
                    self.screen,
                    (255, 0, 0),
                    (
                        int(brick.x),
                        int(brick.y),
                        int(brick.width),
                        int(brick.height)
                    )
                )
                
        # Draw score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self.score.get_score()}", True, (255, 255, 255))
        self.screen.blit(score_text, (10, 10))
        
        # Update display
        pygame.display.flip()
        
    def run(self) -> None:
        """
        Run the main game loop.
        
        This method initializes the game and continues updating and rendering
        until the game ends.
        """
        while self.running:
            self.handle_events()
            self.update()
            self.render()
            self.clock.tick(60)  # 60 FPS
            
        # Quit pygame
        pygame.quit()