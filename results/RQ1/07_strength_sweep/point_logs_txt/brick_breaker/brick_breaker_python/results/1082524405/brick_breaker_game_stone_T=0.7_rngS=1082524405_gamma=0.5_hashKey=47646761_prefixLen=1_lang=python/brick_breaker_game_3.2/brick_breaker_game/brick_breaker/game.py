"""
Game orchestration module for the Brick Breaker game.

This module coordinates the game lifecycle, managing the ball, paddle,
bricks, and score while handling the main game loop and event processing.
"""

import pygame
from typing import List, Tuple
from brick_breaker.ball import Ball
from brick_breaker.paddle import Paddle
from brick_breaker.brick import Brick
from brick_breaker.collision import (
    ball_paddle_collision,
    ball_brick_collision,
    ball_wall_collision
)
from brick_breaker.score import Score


class Game:
    """
    Main game class that orchestrates the Brick Breaker game lifecycle.
    
    This class manages all game entities and handles the primary game loop,
    event processing, and game state updates.
    """
    
    def __init__(self, screen_width: int = 800, screen_height: int = 600):
        """
        Initialize the game with default settings.
        
        Args:
            screen_width (int): Width of the game screen (default: 800).
            screen_height (int): Height of the game screen (default: 600).
        """
        self.screen_width = screen_width
        self.screen_height = screen_height
        
        # Initialize game entities
        self.ball = Ball(
            x=screen_width // 2,
            y=screen_height // 2
        )
        
        self.paddle = Paddle(
            x=screen_width // 2 - 40,
            y=screen_height - 30
        )
        
        # Create bricks grid
        self.bricks = self._create_bricks()
        
        # Initialize score
        self.score = Score()
        
        # Game state
        self.running = False
        
    def _create_bricks(self) -> List[Brick]:
        """
        Create a grid of bricks for the game.
        
        Returns:
            List[Brick]: A list of Brick objects arranged in a grid.
        """
        bricks = []
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        rows = 5
        cols = 10
        
        # Start positions to center the grid
        start_x = (self.screen_width - (cols * (brick_width + brick_padding))) // 2
        start_y = 50
        
        colors = [
            (255, 0, 0),    # Red
            (255, 165, 0),  # Orange
            (255, 255, 0),  # Yellow
            (0, 255, 0),    # Green
            (0, 0, 255)     # Blue
        ]
        
        for row in range(rows):
            color = colors[row % len(colors)]
            for col in range(cols):
                x = start_x + col * (brick_width + brick_padding)
                y = start_y + row * (brick_height + brick_padding)
                bricks.append(Brick(x, y, brick_width, brick_height, color))
                
        return bricks
        
    def run(self) -> None:
        """
        Run the main game loop.
        
        This method initializes Pygame, handles events, updates game state,
        and renders the game until the user quits or the game ends.
        """
        pygame.init()
        screen = pygame.display.set_mode((self.screen_width, self.screen_height))
        pygame.display.set_caption("Brick Breaker")
        clock = pygame.time.Clock()
        
        self.running = True
        
        while self.running:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    self.running = False
                    
            # Get pressed keys for continuous input
            keys = pygame.key.get_pressed()
            
            # Move paddle based on key presses
            if keys[pygame.K_LEFT] or keys[pygame.K_a]:
                self.paddle.move('left', self.screen_width)
            if keys[pygame.K_RIGHT] or keys[pygame.K_d]:
                self.paddle.move('right', self.screen_width)
                
            # Update game state
            self._update()
            
            # Render everything
            self._render(screen)
            
            # Cap the frame rate
            clock.tick(60)
            
        pygame.quit()
        
    def _update(self) -> None:
        """
        Update game state for one frame.
        
        This method handles ball movement, collision detection, and
        game logic updates.
        """
        # Move the ball
        self.ball.move()
        
        # Check wall collisions
        wall_collisions = ball_wall_collision(
            self.ball.rect,
            self.screen_width,
            self.screen_height
        )
        
        # Handle wall collisions
        if wall_collisions['left'] or wall_collisions['right']:
            self.ball.bounce('horizontal')
        if wall_collisions['top']:
            self.ball.bounce('vertical')
        if wall_collisions['bottom']:
            # Game over condition - ball fell below screen
            self.running = False
            
        # Check paddle collision
        if ball_paddle_collision(self.ball.rect, self.paddle.rect):
            self.ball.bounce('vertical')
            
        # Check brick collisions
        for brick in self.bricks:
            if not brick.destroyed and ball_brick_collision(self.ball.rect, brick.rect):
                brick.destroy()
                self.ball.bounce('vertical')
                self.score.update(10)
                break  # Only handle one collision per frame
                
        # Check win condition
        destroyed_bricks = sum(1 for brick in self.bricks if brick.destroyed)
        if self.score.is_win(destroyed_bricks, len(self.bricks)):
            self.running = False
            
    def _render(self, screen: pygame.Surface) -> None:
        """
        Render the current game state to the screen.
        
        Args:
            screen (pygame.Surface): The surface to draw on.
        """
        # Fill screen with black
        screen.fill((0, 0, 0))
        
        # Draw ball
        pygame.draw.circle(
            screen,
            (255, 255, 255),
            (int(self.ball.x), int(self.ball.y)),
            self.ball.radius
        )
        
        # Draw paddle
        pygame.draw.rect(
            screen,
            (255, 255, 255),
            self.paddle.rect
        )
        
        # Draw bricks
        for brick in self.bricks:
            if not brick.destroyed:
                pygame.draw.rect(
                    screen,
                    brick.color,
                    brick.rect
                )
                
        # Draw score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self.score.value}", True, (255, 255, 255))
        screen.blit(score_text, (10, 10))
        
        # Update display
        pygame.display.flip()