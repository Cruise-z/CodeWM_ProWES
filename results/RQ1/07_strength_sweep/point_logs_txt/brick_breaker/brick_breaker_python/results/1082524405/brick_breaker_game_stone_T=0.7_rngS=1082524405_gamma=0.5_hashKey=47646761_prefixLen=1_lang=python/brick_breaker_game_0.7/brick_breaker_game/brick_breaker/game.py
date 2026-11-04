"""
Game lifecycle orchestration for the Brick Breaker game.

This module manages the main game loop, initializes game components,
and coordinates the interaction between game entities.
"""

import pygame
from typing import List
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import (
    detect_ball_bricks_collisions,
    detect_ball_paddle_collision,
    handle_wall_collisions
)
from .score import Score


class Game:
    """
    Main game class that orchestrates the Brick Breaker gameplay.
    
    This class manages the game lifecycle, including initialization,
    game loop execution, and component coordination.
    """

    def __init__(self, screen_width: int = 800, screen_height: int = 600):
        """
        Initialize the game with default screen dimensions.
        
        Args:
            screen_width (int): Width of the game screen (default: 800).
            screen_height (int): Height of the game screen (default: 600).
        """
        # Initialize Pygame
        pygame.init()
        
        # Screen setup
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Brick Breaker")
        
        # Clock for controlling frame rate
        self.clock = pygame.time.Clock()
        
        # Game components
        self.ball = Ball(
            x=screen_width // 2,
            y=screen_height - 50,
            radius=10,
            speed_x=5.0,
            speed_y=-5.0
        )
        
        self.paddle = Paddle(
            x=screen_width // 2 - 50,
            y=screen_height - 30,
            width=100,
            height=15,
            speed=8.0
        )
        
        # Create bricks
        self.bricks: List[Brick] = []
        self._create_bricks()
        
        # Score tracking
        self.score = Score(lives=3)
        
        # Game state
        self.running = False

    def _create_bricks(self) -> None:
        """
        Create the brick layout for the game.
        
        Creates a grid of bricks at the top of the screen.
        """
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        rows = 5
        cols = 10
        
        # Starting position for the brick grid
        start_x = (self.screen_width - (cols * (brick_width + brick_padding))) // 2
        start_y = 50
        
        # Create bricks in a grid pattern
        for row in range(rows):
            for col in range(cols):
                x = start_x + col * (brick_width + brick_padding)
                y = start_y + row * (brick_height + brick_padding)
                
                # Alternate colors for visual appeal
                colors = [
                    (255, 0, 0),   # Red
                    (255, 165, 0), # Orange
                    (255, 255, 0), # Yellow
                    (0, 255, 0),   # Green
                    (0, 0, 255)    # Blue
                ]
                color = colors[row % len(colors)]
                
                brick = Brick(x, y, brick_width, brick_height, color)
                self.bricks.append(brick)

    def run(self) -> None:
        """
        Run the main game loop.
        
        This method controls the game flow, handles events, updates game state,
        and renders the game screen.
        """
        self.running = True
        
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
            self.paddle.keep_in_bounds(self.screen_width)
            
            # Move the ball
            self.ball.move()
            
            # Handle wall collisions
            handle_wall_collisions(self.ball, self.screen_width, self.screen_height)
            
            # Check for collisions with bricks
            collided_bricks = detect_ball_bricks_collisions(self.ball, self.bricks)
            for brick in collided_bricks:
                brick.destroy()
                # Bounce the ball when it hits a brick
                self.ball.bounce('vertical')
            
            # Check for collision with paddle
            if detect_ball_paddle_collision(self.ball, self.paddle):
                self.ball.bounce('vertical')
            
            # Update score based on destroyed bricks
            self.score.update(self.bricks)
            
            # Check for game over conditions
            if self.ball.rect.bottom >= self.screen_height:
                self.score.lose_life()
                if not self.score.is_game_over():
                    # Reset ball position
                    self.ball.rect.x = self.screen_width // 2
                    self.ball.rect.y = self.screen_height - 50
                    self.ball.speed_x = 5.0
                    self.ball.speed_y = -5.0
                else:
                    self.running = False
            
            # Check for win condition
            if self.score.is_win(len(self.bricks)):
                self.running = False
            
            # Render everything
            self._render()
            
            # Control game speed
            self.clock.tick(60)
        
        # Quit Pygame
        pygame.quit()

    def _render(self) -> None:
        """
        Render all game elements to the screen.
        
        Clears the screen and draws all visible game components.
        """
        # Clear screen
        self.screen.fill((0, 0, 0))
        
        # Draw ball
        pygame.draw.circle(
            self.screen,
            (255, 255, 255),
            (self.ball.rect.centerx, self.ball.rect.centery),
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
            if not brick.destroyed:
                pygame.draw.rect(
                    self.screen,
                    brick.color,
                    brick.rect
                )
        
        # Draw score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self.score.score}", True, (255, 255, 255))
        lives_text = font.render(f"Lives: {self.score.lives}", True, (255, 255, 255))
        self.screen.blit(score_text, (10, 10))
        self.screen.blit(lives_text, (10, 50))
        
        # Update display
        pygame.display.flip()