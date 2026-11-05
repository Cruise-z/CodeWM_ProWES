"""
Game lifecycle orchestration for the brick breaker game.

This module manages the main game loop, coordinating the ball, paddle,
bricks, and score to create a complete gaming experience.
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
    
    This class manages the game loop, object updates, collision detection,
    and game state transitions.
    """
    
    def __init__(self, 
                 screen_width: int = 800, 
                 screen_height: int = 600,
                 paddle_width: float = 100.0,
                 paddle_height: float = 15.0,
                 ball_radius: float = 10.0,
                 brick_rows: int = 5,
                 brick_cols: int = 10,
                 brick_width: float = 75.0,
                 brick_height: float = 20.0,
                 brick_padding: float = 5.0) -> None:
        """
        Initialize the game with default parameters.
        
        Args:
            screen_width: Width of the game window
            screen_height: Height of the game window
            paddle_width: Width of the paddle
            paddle_height: Height of the paddle
            ball_radius: Radius of the ball
            brick_rows: Number of rows of bricks
            brick_cols: Number of columns of bricks
            brick_width: Width of each brick
            brick_height: Height of each brick
            brick_padding: Space between bricks
        """
        # Initialize pygame
        pygame.init()
        
        # Screen setup
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Brick Breaker")
        
        # Game objects
        self.ball = Ball(
            x=screen_width // 2,
            y=screen_height // 2,
            radius=ball_radius
        )
        
        self.paddle = Paddle(
            x=(screen_width - paddle_width) // 2,
            y=screen_height - 50,
            width=paddle_width,
            height=paddle_height
        )
        
        # Set paddle bounds
        self.paddle.set_bounds(0, screen_width - paddle_width)
        
        # Create bricks
        self.bricks: List[Brick] = []
        self._create_bricks(brick_rows, brick_cols, brick_width, brick_height, brick_padding)
        
        # Score tracking
        self.score = Score()
        self.score.set_total_bricks(len(self.bricks))
        
        # Game state
        self.lives = 3
        self.running = True
        self.clock = pygame.time.Clock()
        
    def _create_bricks(self, rows: int, cols: int, width: float, height: float, padding: float) -> None:
        """
        Create a grid of bricks for the game.
        
        Args:
            rows: Number of rows of bricks
            cols: Number of columns of bricks
            width: Width of each brick
            height: Height of each brick
            padding: Space between bricks
        """
        start_x = padding
        start_y = 50
        
        for row in range(rows):
            for col in range(cols):
                x = start_x + col * (width + padding)
                y = start_y + row * (height + padding)
                
                # Alternate brick colors for visual appeal
                points = 10 if row < 2 else 20 if row < 4 else 30
                
                brick = Brick(x, y, width, height, points)
                self.bricks.append(brick)
    
    def handle_events(self) -> None:
        """
        Handle pygame events including quit and keyboard input.
        """
        for event in pygame.event.get():
            if event.type == pygame.QUIT:
                self.running = False
    
    def update(self) -> None:
        """
        Update game state for one frame.
        
        Handles ball movement, collision detection, and game logic.
        """
        # Move the paddle
        keys = pygame.key.get_pressed()
        if keys[pygame.K_LEFT]:
            self.paddle.move(-1)
        if keys[pygame.K_RIGHT]:
            self.paddle.move(1)
            
        # Keep paddle within bounds
        self.paddle.constrain_to_bounds()
        
        # Move the ball
        self.ball.move()
        
        # Ball collision with walls
        if self.ball.x - self.ball.radius <= 0 or self.ball.x + self.ball.radius >= self.screen_width:
            self.ball.bounce(horizontal=True)
        if self.ball.y - self.ball.radius <= 0:
            self.ball.bounce(vertical=True)
            
        # Ball collision with paddle
        if check_collision(self.ball, self.paddle):
            self.ball.bounce(vertical=True)
            
        # Ball collision with bricks
        for brick in self.bricks:
            if not brick.is_destroyed() and check_collision(self.ball, brick):
                brick.destroy()
                self.ball.bounce(vertical=True)
                self.score.update(brick.points)
                break  # Only one collision per frame
        
        # Check if ball fell below the paddle
        if self.ball.y > self.screen_height:
            self.lives -= 1
            # Reset ball position
            self.ball.x = self.screen_width // 2
            self.ball.y = self.screen_height // 2
            self.ball.speed_x = 5.0
            self.ball.speed_y = 5.0
            
        # Check win condition
        if self.score.is_winner():
            self.running = False
            
        # Check lose condition
        if self.score.is_loser(self.lives):
            self.running = False
    
    def render(self) -> None:
        """
        Render all game objects to the screen.
        """
        # Clear screen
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
            (255, 255, 255),
            (int(self.paddle.x), int(self.paddle.y), int(self.paddle.width), int(self.paddle.height))
        )
        
        # Draw bricks
        for brick in self.bricks:
            if not brick.is_destroyed():
                pygame.draw.rect(
                    self.screen,
                    (255, 0, 0),
                    (int(brick.x), int(brick.y), int(brick.width), int(brick.height))
                )
        
        # Draw score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self.score.get_score()}", True, (255, 255, 255))
        self.screen.blit(score_text, (10, 10))
        
        # Draw lives
        lives_text = font.render(f"Lives: {self.lives}", True, (255, 255, 255))
        self.screen.blit(lives_text, (10, 50))
        
        # Update display
        pygame.display.flip()
    
    def run(self) -> None:
        """
        Run the main game loop.
        
        This method continues until the game ends due to win or loss condition,
        or user quitting the application.
        """
        while self.running:
            self.handle_events()
            self.update()
            self.render()
            self.clock.tick(60)  # 60 FPS
            
        # Show final message
        font = pygame.font.Font(None, 72)
        if self.score.is_winner():
            text = font.render("You Win!", True, (0, 255, 0))
        else:
            text = font.render("Game Over", True, (255, 0, 0))
            
        text_rect = text.get_rect(center=(self.screen_width//2, self.screen_height//2))
        self.screen.blit(text, text_rect)
        pygame.display.flip()
        
        # Wait a bit before closing
        pygame.time.wait(3000)
        pygame.quit()