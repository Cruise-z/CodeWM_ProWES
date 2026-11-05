"""
Game lifecycle orchestration for the brick breaker game.

This module manages the main game loop, initializes game components,
and coordinates the interaction between game entities.
"""

import pygame
from typing import List, Optional
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import check_collision, handle_ball_paddle_collision, handle_ball_brick_collision
from .score import Score


class Game:
    """
    Main game class that orchestrates the brick breaker game lifecycle.
    
    This class manages the game state, initializes components, and runs
    the main game loop.
    """
    
    def __init__(self, 
                 screen_width: int = 800,
                 screen_height: int = 600,
                 ball_start_x: int = 400,
                 ball_start_y: int = 300,
                 paddle_start_x: int = 360,
                 paddle_start_y: int = 550,
                 brick_rows: int = 5,
                 brick_cols: int = 10) -> None:
        """
        Initialize the game with default settings.
        
        Args:
            screen_width: Width of the game screen (default: 800)
            screen_height: Height of the game screen (default: 600)
            ball_start_x: Initial x-coordinate of the ball (default: 400)
            ball_start_y: Initial y-coordinate of the ball (default: 300)
            paddle_start_x: Initial x-coordinate of the paddle (default: 360)
            paddle_start_y: Initial y-coordinate of the paddle (default: 550)
            brick_rows: Number of rows of bricks (default: 5)
            brick_cols: Number of columns of bricks (default: 10)
        """
        # Initialize Pygame
        pygame.init()
        
        # Screen setup
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Brick Breaker")
        
        # Game components
        self.ball = Ball(ball_start_x, ball_start_y)
        self.paddle = Paddle(paddle_start_x, paddle_start_y)
        self.bricks: List[Brick] = []
        self.score = Score()
        
        # Game state
        self.running = False
        self.clock = pygame.time.Clock()
        
        # Create bricks
        self._create_bricks(brick_rows, brick_cols)
        
    def _create_bricks(self, rows: int, cols: int) -> None:
        """
        Create a grid of bricks at the top of the screen.
        
        Args:
            rows: Number of rows of bricks
            cols: Number of columns of bricks
        """
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        start_x = (self.screen_width - (cols * (brick_width + brick_padding))) // 2
        start_y = 50
        
        for row in range(rows):
            for col in range(cols):
                x = start_x + col * (brick_width + brick_padding)
                y = start_y + row * (brick_height + brick_padding)
                self.bricks.append(Brick(x, y, brick_width, brick_height))
                
    def _handle_events(self) -> None:
        """Handle pygame events including quitting and paddle movement."""
        for event in pygame.event.get():
            if event.type == pygame.QUIT:
                self.running = False
                
    def _update_game_state(self) -> None:
        """
        Update the game state including ball movement and collision detection.
        
        Handles ball movement, collision detection, and game logic updates.
        """
        # Move the ball
        self.ball.move()
        
        # Handle collisions with walls
        if self.ball.rect.left <= 0 or self.ball.rect.right >= self.screen_width:
            self.ball.bounce(horizontal=True)
        if self.ball.rect.top <= 0:
            self.ball.bounce(vertical=True)
            
        # Handle collision with paddle
        if check_collision(self.ball, self.paddle):
            handle_ball_paddle_collision(self.ball, self.paddle)
            
        # Handle collisions with bricks
        for brick in self.bricks[:]:  # Iterate over a copy to allow removal
            if check_collision(self.ball, brick):
                handle_ball_brick_collision(self.ball, brick)
                self.score.update(10)
                # Remove destroyed brick from list
                self.bricks.remove(brick)
                
        # Handle ball going below screen (lose a life)
        if self.ball.rect.top > self.screen_height:
            # Reset ball position
            self.ball.reset_position(self.screen_width // 2, self.screen_height // 2)
            
        # Keep paddle within screen bounds
        self.paddle.clamp_to_bounds(self.screen_width)
        
    def _draw_objects(self) -> None:
        """Draw all game objects to the screen."""
        # Fill screen with black
        self.screen.fill((0, 0, 0))
        
        # Draw ball
        pygame.draw.circle(self.screen, (255, 255, 255), 
                          (self.ball.rect.centerx, self.ball.rect.centery), 
                          self.ball.radius)
        
        # Draw paddle
        pygame.draw.rect(self.screen, (255, 255, 255), self.paddle.rect)
        
        # Draw bricks
        for brick in self.bricks:
            if brick.is_alive():
                pygame.draw.rect(self.screen, (255, 0, 0), brick.rect)
                
        # Draw score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self.score.value}", True, (255, 255, 255))
        self.screen.blit(score_text, (10, 10))
        
        # Update display
        pygame.display.flip()
        
    def _handle_input(self) -> None:
        """Process keyboard input for paddle movement."""
        keys = pygame.key.get_pressed()
        direction = 0
        if keys[pygame.K_LEFT]:
            direction = -1
        elif keys[pygame.K_RIGHT]:
            direction = 1
            
        self.paddle.move(direction)
        
    def run(self) -> None:
        """
        Run the main game loop.
        
        Initializes the game and continues running until the user quits.
        """
        self.running = True
        
        while self.running:
            self._handle_events()
            self._handle_input()
            self._update_game_state()
            self._draw_objects()
            
            # Control game speed
            self.clock.tick(60)
            
        # Clean up
        pygame.quit()