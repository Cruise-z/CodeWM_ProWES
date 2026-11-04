"""
Game lifecycle orchestration for the Brick Breaker game.

This module manages the overall game flow, including initializing
game objects, running the main game loop, and handling game states.
"""

import pygame
from typing import List, Optional
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import check_collision, handle_ball_collision
from .score import Score


class Game:
    """
    Orchestrates the Brick Breaker game lifecycle.
    
    This class manages the initialization of game objects, the main game loop,
    and the coordination between different game components.
    """

    def __init__(self, screen_width: int = 800, screen_height: int = 600):
        """
        Initialize a new Game instance.
        
        Args:
            screen_width: Width of the game screen (default: 800)
            screen_height: Height of the game screen (default: 600)
        """
        # Initialize Pygame
        pygame.init()
        
        # Set up the display
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Brick Breaker")
        
        # Game clock for controlling frame rate
        self.clock = pygame.time.Clock()
        
        # Game state variables
        self.running = False
        
        # Initialize game objects
        self.ball = Ball(screen_width // 2, screen_height // 2)
        self.paddle = Paddle(screen_width // 2, screen_height - 50)
        
        # Create bricks
        self.bricks: List[Brick] = []
        self._create_bricks()
        
        # Initialize score
        self.score = Score()
        self.score.set_total_bricks(len(self.bricks))

    def _create_bricks(self) -> None:
        """
        Create the brick layout for the game.
        
        This method creates a grid of bricks at the top of the screen.
        """
        # Define brick parameters
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        rows = 5
        cols = 10
        
        # Calculate starting position to center the brick wall
        total_width = cols * (brick_width + brick_padding) - brick_padding
        start_x = (self.screen_width - total_width) // 2
        start_y = 50
        
        # Create bricks in a grid pattern
        for row in range(rows):
            for col in range(cols):
                x = start_x + col * (brick_width + brick_padding)
                y = start_y + row * (brick_height + brick_padding)
                # Alternate colors for visual appeal
                color = (255, 0, 0) if row % 2 == 0 else (0, 255, 0)
                self.bricks.append(Brick(x, y, brick_width, brick_height, color))

    def _handle_events(self) -> None:
        """
        Process pygame events including keyboard input and window closing.
        """
        for event in pygame.event.get():
            if event.type == pygame.QUIT:
                self.running = False

    def _handle_input(self) -> None:
        """
        Process player input for paddle movement.
        """
        keys = pygame.key.get_pressed()
        if keys[pygame.K_LEFT]:
            self.paddle.move('left', self.screen_width)
        if keys[pygame.K_RIGHT]:
            self.paddle.move('right', self.screen_width)

    def _update_game_state(self) -> None:
        """
        Update the state of all game objects.
        """
        # Move the ball
        self.ball.move()
        
        # Check for collisions with walls
        if self.ball.rect.left <= 0 or self.ball.rect.right >= self.screen_width:
            self.ball.bounce('horizontal')
        if self.ball.rect.top <= 0:
            self.ball.bounce('vertical')
            
        # Check for collision with paddle
        if check_collision(self.ball.rect, self.paddle.rect):
            # Calculate new ball speed based on where it hit the paddle
            new_speed_x, new_speed_y = handle_ball_collision(
                self.ball.rect, self.paddle.rect, self.ball.speed_x, self.ball.speed_y
            )
            self.ball.speed_x = new_speed_x
            self.ball.speed_y = new_speed_y
            
        # Check for collisions with bricks
        for brick in self.bricks:
            if not brick.destroyed and check_collision(self.ball.rect, brick.rect):
                brick.destroy()
                # Calculate new ball speed based on where it hit the brick
                new_speed_x, new_speed_y = handle_ball_collision(
                    self.ball.rect, brick.rect, self.ball.speed_x, self.ball.speed_y
                )
                self.ball.speed_x = new_speed_x
                self.ball.speed_y = new_speed_y
                break  # Only handle one collision per frame
                
        # Update score
        self.score.update(self.bricks)
        
        # Check for win condition
        if self.score.is_win():
            self.running = False

    def _draw_objects(self) -> None:
        """
        Draw all game objects to the screen.
        """
        # Fill the screen with black
        self.screen.fill((0, 0, 0))
        
        # Draw the ball
        pygame.draw.circle(
            self.screen,
            (255, 255, 255),
            self.ball.rect.center,
            self.ball.radius
        )
        
        # Draw the paddle
        pygame.draw.rect(
            self.screen,
            (0, 255, 255),
            self.paddle.rect
        )
        
        # Draw the bricks
        for brick in self.bricks:
            if not brick.destroyed:
                pygame.draw.rect(
                    self.screen,
                    brick.color,
                    brick.rect
                )
        
        # Draw the score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self.score.score}", True, (255, 255, 255))
        self.screen.blit(score_text, (10, 10))
        
        # Update the display
        pygame.display.flip()

    def run(self) -> None:
        """
        Run the main game loop.
        
        This method initializes the game and runs until the player wins
        or quits the game.
        """
        self.running = True
        
        while self.running:
            # Handle events
            self._handle_events()
            
            # Handle input
            self._handle_input()
            
            # Update game state
            self._update_game_state()
            
            # Draw everything
            self._draw_objects()
            
            # Control the frame rate
            self.clock.tick(60)
        
        # Clean up
        pygame.quit()