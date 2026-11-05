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
    check_collision,
    ball_paddle_collision,
    ball_brick_collision,
    ball_wall_collision
)
from brick_breaker.score import Score


class Game:
    """
    Main game class that orchestrates the Brick Breaker gameplay.
    
    This class manages the game state, including the ball, paddle, bricks,
    and score, and controls the main game loop and event handling.
    """

    def __init__(self, screen_width: int = 800, screen_height: int = 600):
        """
        Initialize the game with default screen size and game objects.
        
        Args:
            screen_width (int): Width of the game screen (default: 800).
            screen_height (int): Height of the game screen (default: 600).
        """
        self.screen_width = screen_width
        self.screen_height = screen_height
        
        # Initialize game objects
        self.ball = Ball(
            x=screen_width // 2,
            y=screen_height // 2,
            radius=10,
            speed_x=5.0,
            speed_y=-5.0
        )
        
        self.paddle = Paddle(
            x=screen_width // 2 - 40,
            y=screen_height - 30,
            width=80,
            height=10,
            speed=8.0
        )
        
        # Create bricks
        self.bricks: List[Brick] = []
        self._create_bricks()
        
        # Initialize score
        self.score = Score(initial_value=0)
        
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
        
        # Calculate starting position to center the brick wall
        start_x = (self.screen_width - (cols * (brick_width + brick_padding))) // 2
        start_y = 50
        
        # Create bricks
        for row in range(rows):
            for col in range(cols):
                x = start_x + col * (brick_width + brick_padding)
                y = start_y + row * (brick_height + brick_padding)
                # Alternate colors for visual appeal
                color = (255, 0, 0) if row % 2 == 0 else (0, 255, 0)
                self.bricks.append(Brick(x, y, brick_width, brick_height, color))

    def run(self) -> None:
        """
        Run the main game loop.
        
        Initializes pygame, handles events, updates game state, and renders
        the game until the player quits or wins/loses.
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
            
            # Handle continuous key presses for paddle movement
            keys = pygame.key.get_pressed()
            if keys[pygame.K_LEFT]:
                self.paddle.move('left', self.screen_width)
            if keys[pygame.K_RIGHT]:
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
        Update the game state for one frame.
        
        Handles ball movement, collision detection, and game logic.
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
            # Game over - ball fell below screen
            self.running = False
        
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
        
        # Destroy collided bricks
        for brick in bricks_to_destroy:
            brick.destroy()
        
        # Check win condition
        destroyed_count = sum(1 for brick in self.bricks if brick.destroyed)
        if self.score.is_win(destroyed_count, len(self.bricks)):
            self.running = False

    def _render(self, screen: pygame.Surface) -> None:
        """
        Render the current game state to the screen.
        
        Draws all game objects including the ball, paddle, bricks, and score.
        
        Args:
            screen (pygame.Surface): The pygame surface to draw on.
        """
        # Clear screen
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
        
        # Update display
        pygame.display.flip()