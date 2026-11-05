"""
Game lifecycle orchestration for the brick breaker game.

This module manages the main game loop, initializes game components,
and coordinates the interaction between game entities.
"""

import pygame
from typing import List, Tuple
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import check_collision, handle_ball_paddle_collision, handle_ball_brick_collision, handle_wall_collision
from .score import Score


class Game:
    """
    Manages the overall game lifecycle and coordination of game elements.
    
    This class handles the main game loop, initializes game components,
    and manages interactions between the ball, paddle, bricks, and score.
    """
    
    def __init__(self, screen_width: int = 800, screen_height: int = 600) -> None:
        """
        Initialize the game with default screen size and components.
        
        Args:
            screen_width: Width of the game screen (default: 800)
            screen_height: Height of the game screen (default: 600)
        """
        # Screen setup
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Brick Breaker")
        
        # Game components
        self.ball = Ball(screen_width // 2, screen_height // 2)
        self.paddle = Paddle(screen_width // 2, screen_height - 50)
        self.bricks: List[Brick] = []
        self.score = Score()
        
        # Game state
        self.running = False
        
        # Initialize bricks
        self._initialize_bricks()
        
    def _initialize_bricks(self) -> None:
        """Initialize the brick layout at the start of the game."""
        # Clear existing bricks
        self.bricks.clear()
        
        # Define brick parameters
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        rows = 5
        cols = 10
        
        # Calculate starting position to center the bricks
        start_x = (self.screen_width - (cols * (brick_width + brick_padding))) // 2
        start_y = 50
        
        # Create bricks
        for row in range(rows):
            for col in range(cols):
                x = start_x + col * (brick_width + brick_padding)
                y = start_y + row * (brick_height + brick_padding)
                
                # Alternate colors for visual appeal
                colors = [(255, 0, 0), (255, 165, 0), (255, 255, 0), (0, 255, 0), (0, 0, 255)]
                color = colors[row % len(colors)]
                
                self.bricks.append(Brick(x, y, brick_width, brick_height, color))
    
    def run(self) -> None:
        """
        Run the main game loop.
        
        This method controls the game flow, handles events, updates game state,
        and renders the game screen.
        """
        pygame.init()
        clock = pygame.time.Clock()
        self.running = True
        
        while self.running:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    self.running = False
                    
            # Handle paddle movement
            keys = pygame.key.get_pressed()
            if keys[pygame.K_LEFT]:
                self.paddle.move('left')
            if keys[pygame.K_RIGHT]:
                self.paddle.move('right')
            
            # Keep paddle in bounds
            self.paddle.keep_in_bounds(self.screen_width)
            
            # Move the ball
            self.ball.move()
            
            # Handle wall collisions
            handle_wall_collision(self.ball, self.screen_width, self.screen_height)
            
            # Handle ball-paddle collision
            if check_collision(self.ball, self.paddle):
                handle_ball_paddle_collision(self.ball, self.paddle)
            
            # Handle ball-brick collisions
            for brick in self.bricks[:]:  # Iterate over a copy to allow removal
                if not brick.is_destroyed() and check_collision(self.ball, brick):
                    handle_ball_brick_collision(self.ball, brick)
                    self.score.update(100)  # Add points for destroying a brick
                    
                    # Remove destroyed brick from list
                    if brick.is_destroyed():
                        self.bricks.remove(brick)
            
            # Check if ball is out of bounds (bottom of screen)
            if self.ball.rect.bottom > self.screen_height:
                self.score.lose_life()
                if self.score.is_game_over():
                    self.running = False
                else:
                    # Reset ball position
                    self.ball = Ball(self.screen_width // 2, self.screen_height // 2)
            
            # Check win condition
            if self.score.is_win(len(self.bricks)):
                self.running = False
            
            # Draw everything
            self.screen.fill((0, 0, 0))  # Clear screen with black
            
            # Draw paddle
            pygame.draw.rect(self.screen, (255, 255, 255), self.paddle.rect)
            
            # Draw ball
            pygame.draw.circle(self.screen, (255, 255, 255), 
                              (int(self.ball.rect.centerx), int(self.ball.rect.centery)), 
                              self.ball.radius)
            
            # Draw bricks
            for brick in self.bricks:
                if not brick.is_destroyed():
                    pygame.draw.rect(self.screen, brick.color, brick.rect)
            
            # Draw score
            font = pygame.font.Font(None, 36)
            score_text = font.render(f"Score: {self.score.points}", True, (255, 255, 255))
            lives_text = font.render(f"Lives: {self.score.lives}", True, (255, 255, 255))
            self.screen.blit(score_text, (10, 10))
            self.screen.blit(lives_text, (10, 50))
            
            pygame.display.flip()
            clock.tick(60)  # 60 FPS
        
        pygame.quit()