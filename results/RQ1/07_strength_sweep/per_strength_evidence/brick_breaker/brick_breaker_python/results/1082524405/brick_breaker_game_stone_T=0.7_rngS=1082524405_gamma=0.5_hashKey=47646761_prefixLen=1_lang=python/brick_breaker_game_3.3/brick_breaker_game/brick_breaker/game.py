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
        Initialize the Game with screen dimensions and create game entities.
        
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
        
        # Create bricks in a grid pattern
        self.bricks: List[Brick] = []
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        bricks_per_row = screen_width // (brick_width + brick_padding)
        rows = 5
        
        for row in range(rows):
            for col in range(bricks_per_row):
                x = col * (brick_width + brick_padding) + brick_padding
                y = row * (brick_height + brick_padding) + brick_padding + 50
                # Alternate colors for visual appeal
                color = (
                    255 if row % 3 == 0 else 0,
                    255 if row % 3 == 1 else 0,
                    255 if row % 3 == 2 else 0
                )
                self.bricks.append(Brick(x, y, brick_width, brick_height, color))
        
        self.score = Score()
        
    def run(self) -> None:
        """
        Run the main game loop.
        
        This method initializes pygame, sets up the display, and runs the
        game loop until the player wins or loses.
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
            if keys[pygame.K_LEFT]:
                self.paddle.move('left', self.screen_width)
            if keys[pygame.K_RIGHT]:
                self.paddle.move('right', self.screen_width)
                
            # Update game state
            self._update()
            
            # Render everything
            screen.fill((0, 0, 0))  # Clear screen with black
            self._render(screen)
            
            # Update display
            pygame.display.flip()
            clock.tick(60)  # Cap at 60 FPS
            
        pygame.quit()
        
    def _update(self) -> None:
        """
        Update the game state for one frame.
        
        This includes moving the ball, checking collisions, updating scores,
        and determining win/lose conditions.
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
            # Game over if ball goes below screen
            return
            
        # Check paddle collision
        if ball_paddle_collision(self.ball.rect, self.paddle.rect):
            self.ball.bounce('vertical')
            
        # Check brick collisions
        bricks_to_destroy = []
        for brick in self.bricks:
            if not brick.destroyed and ball_brick_collision(self.ball.rect, brick.rect):
                brick.destroy()
                bricks_to_destroy.append(brick)
                self.score.update(10)
                
        # Update score based on destroyed bricks
        if bricks_to_destroy:
            # Score already updated in the loop above
            pass
            
        # Check win condition
        destroyed_count = sum(1 for brick in self.bricks if brick.destroyed)
        if self.score.is_win(destroyed_count, len(self.bricks)):
            # Win condition - could display win message or restart
            pass
            
    def _render(self, screen: pygame.Surface) -> None:
        """
        Render all game entities to the screen.
        
        Args:
            screen (pygame.Surface): The pygame surface to draw on.
        """
        # Draw the ball
        pygame.draw.circle(
            screen, 
            (255, 255, 255), 
            (int(self.ball.x), int(self.ball.y)), 
            self.ball.radius
        )
        
        # Draw the paddle
        pygame.draw.rect(
            screen, 
            (0, 255, 0), 
            self.paddle.rect
        )
        
        # Draw the bricks
        for brick in self.bricks:
            if not brick.destroyed:
                pygame.draw.rect(
                    screen, 
                    brick.color, 
                    brick.rect
                )
                
        # Draw the score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self.score.value}", True, (255, 255, 255))
        screen.blit(score_text, (10, 10))