"""
Game lifecycle orchestration for the brick breaker game.

This module manages the main game loop, coordinating the ball, paddle,
bricks, and score systems to create a complete gameplay experience.
"""

import pygame
from typing import List, Tuple
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import check_collision, handle_ball_paddle_collision, handle_ball_brick_collision
from .score import Score


class Game:
    """
    Main game class that orchestrates the brick breaker gameplay.
    
    This class manages the game loop, initializes game objects, and handles
    the interaction between game entities.
    """
    
    def __init__(self, screen_width: int = 800, screen_height: int = 600):
        """
        Initialize the game with default screen dimensions.
        
        Args:
            screen_width: Width of the game screen (default: 800)
            screen_height: Height of the game screen (default: 600)
        """
        # Initialize pygame
        pygame.init()
        
        # Screen setup
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Brick Breaker")
        
        # Game objects
        self.ball = Ball(screen_width // 2, screen_height // 2)
        self.paddle = Paddle(screen_width // 2, screen_height - 50)
        
        # Create bricks in a grid pattern
        self.bricks: List[Brick] = []
        brick_rows = 5
        brick_cols = 10
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        start_x = (screen_width - (brick_cols * (brick_width + brick_padding))) // 2
        start_y = 50
        
        for row in range(brick_rows):
            for col in range(brick_cols):
                x = start_x + col * (brick_width + brick_padding)
                y = start_y + row * (brick_height + brick_padding)
                # Alternate colors for visual appeal
                color = (255, 0, 0) if row % 2 == 0 else (0, 255, 0)
                self.bricks.append(Brick(x, y, brick_width, brick_height, color))
        
        # Score tracking
        self.score = Score()
        
        # Game state
        self.running = False
        
    def run(self) -> None:
        """
        Run the main game loop.
        
        This method controls the game flow, handling events, updating game state,
        and rendering the screen until the game ends.
        """
        self.running = True
        
        # Clock for controlling frame rate
        clock = pygame.time.Clock()
        
        while self.running:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    self.running = False
                    
            # Handle continuous key presses for paddle movement
            keys = pygame.key.get_pressed()
            if keys[pygame.K_LEFT]:
                self.paddle.move('left')
            if keys[pygame.K_RIGHT]:
                self.paddle.move('right')
                
            # Keep paddle within screen bounds
            self.paddle.constrain_to_bounds(self.screen_width)
            
            # Move the ball
            self.ball.move()
            
            # Handle ball collisions
            self._handle_collisions()
            
            # Update score based on destroyed bricks
            self.score.update(self.bricks)
            
            # Draw everything
            self._draw()
            
            # Control frame rate
            clock.tick(60)
            
        # Quit pygame when game ends
        pygame.quit()
        
    def _handle_collisions(self) -> None:
        """
        Handle all collision detections and responses.
        
        This private method checks for collisions between the ball and other
        game objects, and applies appropriate responses.
        """
        # Wall collisions
        if self.ball.rect.left <= 0 or self.ball.rect.right >= self.screen_width:
            self.ball.bounce('horizontal')
        if self.ball.rect.top <= 0:
            self.ball.bounce('vertical')
            
        # Paddle collision
        paddle_collision_type = handle_ball_paddle_collision(self.ball.rect, self.paddle.rect)
        if paddle_collision_type != 'none':
            self.ball.bounce(paddle_collision_type)
            
        # Brick collisions
        for brick in self.bricks:
            if not brick.is_destroyed():
                collision_type = handle_ball_brick_collision(self.ball.rect, brick.rect)
                if collision_type != 'none':
                    brick.destroy()
                    self.ball.bounce(collision_type)
                    
    def _draw(self) -> None:
        """
        Draw all game elements to the screen.
        
        This private method clears the screen and redraws all visible game objects.
        """
        # Clear screen
        self.screen.fill((0, 0, 0))
        
        # Draw ball
        pygame.draw.circle(
            self.screen,
            (255, 255, 255),
            self.ball.get_position(),
            self.ball.radius
        )
        
        # Draw paddle
        pygame.draw.rect(
            self.screen,
            (255, 255, 255),
            self.paddle.rect
        )
        
        # Draw bricks
        for brick in self.bricks:
            if not brick.is_destroyed():
                pygame.draw.rect(
                    self.screen,
                    brick.color,
                    brick.rect
                )
        
        # Draw score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self.score.get_score()}", True, (255, 255, 255))
        self.screen.blit(score_text, (10, 10))
        
        # Update display
        pygame.display.flip()