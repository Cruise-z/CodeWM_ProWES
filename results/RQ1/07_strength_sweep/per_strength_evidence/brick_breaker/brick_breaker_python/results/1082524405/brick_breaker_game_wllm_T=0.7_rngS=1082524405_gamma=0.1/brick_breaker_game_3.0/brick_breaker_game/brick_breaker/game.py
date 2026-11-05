"""
Game lifecycle orchestration for the Brick Breaker game.

This module manages the main game loop, initializes game entities,
and coordinates the interaction between different game components.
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
    Main game controller that orchestrates the Brick Breaker gameplay.
    
    This class manages the game state, initializes all entities, runs the
    main game loop, and handles the coordination between different game components.
    """

    def __init__(self, screen_width: int = 800, screen_height: int = 600) -> None:
        """
        Initialize the game with default screen dimensions.
        
        Args:
            screen_width: Width of the game screen (default: 800)
            screen_height: Height of the game screen (default: 600)
        """
        self.screen_width = screen_width
        self.screen_height = screen_height
        
        # Initialize Pygame
        pygame.init()
        
        # Create the game window
        self.screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Brick Breaker")
        
        # Create game entities
        self.ball = Ball(
            x=screen_width // 2,
            y=screen_height // 2,
            radius=10,
            speed_x=5.0,
            speed_y=-5.0
        )
        
        self.paddle = Paddle(
            x=screen_width // 2,
            y=screen_height - 50,
            width=80,
            height=10,
            speed=8.0
        )
        
        # Create bricks (5 rows, 10 columns)
        self.bricks: List[Brick] = []
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        start_x = brick_padding
        start_y = 50
        
        for row in range(5):
            for col in range(10):
                x = start_x + col * (brick_width + brick_padding)
                y = start_y + row * (brick_height + brick_padding)
                self.bricks.append(Brick(x, y, brick_width, brick_height))
        
        # Initialize score tracking
        self.score = Score()
        
        # Game state
        self.running = False
        
        # Clock for controlling frame rate
        self.clock = pygame.time.Clock()

    def run(self) -> None:
        """
        Run the main game loop.
        
        This method initializes the game state and runs the primary game loop,
        handling events, updating game state, and rendering the screen.
        """
        self.running = True
        
        while self.running:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    self.running = False
            
            # Handle continuous key presses for paddle movement
            keys = pygame.key.get_pressed()
            direction = 0
            if keys[pygame.K_LEFT]:
                direction = -1
            elif keys[pygame.K_RIGHT]:
                direction = 1
            
            # Move paddle
            self.paddle.move(direction)
            self.paddle.keep_in_bounds(self.screen_width)
            
            # Move ball
            self.ball.move()
            
            # Handle wall collisions
            self._handle_wall_collisions()
            
            # Handle paddle collision
            if check_collision(self.ball, self.paddle):
                handle_ball_paddle_collision(self.ball, self.paddle)
            
            # Handle brick collisions
            for brick in self.bricks:
                if not brick.is_destroyed() and check_collision(self.ball, brick):
                    handle_ball_brick_collision(self.ball, brick)
                    self.score.update(10)
                    break  # Only process one collision per frame
            
            # Check if all bricks are destroyed
            if all(brick.is_destroyed() for brick in self.bricks):
                self.score.set_game_won()
            
            # Check if ball is out of bounds (lose condition)
            if self.ball.rect.top > self.screen_height:
                self.score.set_game_lost()
            
            # Draw everything
            self._draw()
            
            # Control frame rate
            self.clock.tick(60)
        
        # Quit Pygame
        pygame.quit()

    def _handle_wall_collisions(self) -> None:
        """
        Handle collisions with screen boundaries.
        
        This method checks if the ball hits the left/right/top/bottom walls
        and reverses its direction accordingly.
        """
        # Left and right walls
        if self.ball.rect.left <= 0 or self.ball.rect.right >= self.screen_width:
            self.ball.bounce(horizontal=True)
        
        # Top wall
        if self.ball.rect.top <= 0:
            self.ball.bounce(vertical=True)
        
        # Bottom wall (lose condition)
        if self.ball.rect.bottom >= self.screen_height:
            self.score.set_game_lost()

    def _draw(self) -> None:
        """
        Draw all game elements to the screen.
        
        This method clears the screen and redraws the ball, paddle, bricks,
        and score information.
        """
        # Fill the screen with black
        self.screen.fill((0, 0, 0))
        
        # Draw the ball
        pygame.draw.circle(
            self.screen,
            (255, 255, 255),
            self.ball.get_position(),
            self.ball.radius
        )
        
        # Draw the paddle
        pygame.draw.rect(
            self.screen,
            (0, 255, 0),
            self.paddle.rect
        )
        
        # Draw the bricks
        for brick in self.bricks:
            if not brick.is_destroyed():
                pygame.draw.rect(
                    self.screen,
                    (255, 0, 0),
                    brick.rect
                )
        
        # Draw the score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self.score.get_score()}", True, (255, 255, 255))
        self.screen.blit(score_text, (10, 10))
        
        # Update the display
        pygame.display.flip()