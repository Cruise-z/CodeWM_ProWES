"""
Game orchestration module for the Brick Breaker game.

This module manages the overall game lifecycle, including initializing
game objects, running the main game loop, and handling game states.
"""

import pygame
from typing import List, Tuple
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import (
    check_collision,
    ball_paddle_collision,
    ball_brick_collision,
    wall_collision
)
from .score import Score


class Game:
    """
    Main game class that orchestrates the Brick Breaker game.
    
    This class handles the initialization of game objects, the main game loop,
    and the coordination of game events such as collisions and scoring.
    """

    def __init__(self, screen_width: int = 800, screen_height: int = 600):
        """
        Initialize the Game with screen dimensions and create game objects.
        
        Args:
            screen_width (int): Width of the game screen (default: 800).
            screen_height (int): Height of the game screen (default: 600).
        """
        self.screen_width = screen_width
        self.screen_height = screen_height
        
        # Initialize game objects
        self.ball = Ball(
            x=screen_width // 2,
            y=screen_height // 2
        )
        
        self.paddle = Paddle(
            x=screen_width // 2 - 50,
            y=screen_height - 50
        )
        
        # Create bricks in a grid pattern
        self.bricks: List[Brick] = []
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        rows = 5
        cols = 10
        
        for row in range(rows):
            for col in range(cols):
                x = col * (brick_width + brick_padding) + brick_padding
                y = row * (brick_height + brick_padding) + brick_padding + 50
                brick = Brick(x, y)
                self.bricks.append(brick)
        
        self.score = Score()

    def run(self) -> None:
        """
        Run the main game loop.
        
        This method initializes pygame, sets up the display, and runs the
        game loop until the game ends.
        """
        pygame.init()
        screen = pygame.display.set_mode((self.screen_width, self.screen_height))
        pygame.display.set_caption("Brick Breaker")
        clock = pygame.time.Clock()
        
        running = True
        while running:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    running = False
            
            # Get pressed keys for continuous input
            keys = pygame.key.get_pressed()
            
            # Move paddle based on key presses
            if keys[pygame.K_LEFT]:
                self.paddle.move('left', self.screen_width)
            if keys[pygame.K_RIGHT]:
                self.paddle.move('right', self.screen_width)
            
            # Update game state
            self._update_game_state()
            
            # Draw everything
            screen.fill((0, 0, 0))  # Clear screen with black
            self._draw_game_objects(screen)
            
            # Update display
            pygame.display.flip()
            clock.tick(60)  # 60 FPS
        
        pygame.quit()
    
    def _update_game_state(self) -> None:
        """
        Update the game state including ball movement and collision detection.
        
        This private method handles moving the ball, checking for collisions,
        updating scores, and determining game outcomes.
        """
        # Move the ball
        self.ball.move()
        
        # Check wall collisions
        wall_collisions = wall_collision(
            self.ball.rect,
            self.screen_width,
            self.screen_height
        )
        
        # Handle wall bounces
        if 'left' in wall_collisions or 'right' in wall_collisions:
            self.ball.bounce('horizontal')
        if 'top' in wall_collisions:
            self.ball.bounce('vertical')
        if 'bottom' in wall_collisions:
            # Game over condition - ball fell below screen
            return
        
        # Check paddle collision
        if ball_paddle_collision(self.ball.rect, self.paddle.rect):
            self.ball.bounce('vertical')
        
        # Check brick collisions
        bricks_to_destroy = []
        for brick in self.bricks:
            if not brick.destroyed and ball_brick_collision(self.ball.rect, brick.rect):
                bricks_to_destroy.append(brick)
                self.ball.bounce('vertical')
                self.score.update(10)
        
        # Destroy bricks that were hit
        for brick in bricks_to_destroy:
            brick.destroy()
        
        # Check win condition
        destroyed_count = sum(1 for brick in self.bricks if brick.destroyed)
        if self.score.is_game_won(destroyed_count, len(self.bricks)):
            # Game won - reset or show win screen
            pass
    
    def _draw_game_objects(self, screen: pygame.Surface) -> None:
        """
        Draw all game objects on the screen.
        
        Args:
            screen (pygame.Surface): The pygame surface to draw on.
        """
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
            (0, 255, 0),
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