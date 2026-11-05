"""
Game module for the Brick Breaker game.

This module defines the Game class which orchestrates the game lifecycle,
managing the ball, paddle, bricks, and score while handling the main game loop.
"""

import pygame
from typing import List, Optional
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import check_ball_paddle_collision, check_ball_brick_collision
from .score import Score


class Game:
    """
    Main game class that orchestrates the Brick Breaker gameplay.

    This class manages the game loop, initializes game objects, handles user input,
    processes collisions, and updates the game state.
    """

    def __init__(self, screen_width: int = 800, screen_height: int = 600):
        """
        Initialize a new Game instance.

        Args:
            screen_width (int): Width of the game screen. Defaults to 800.
            screen_height (int): Height of the game screen. Defaults to 600.
        """
        # Initialize Pygame
        pygame.init()
        
        # Set up the display
        self._screen_width = screen_width
        self._screen_height = screen_height
        self._screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Brick Breaker")
        
        # Game objects
        self._ball: Optional[Ball] = None
        self._paddle: Optional[Paddle] = None
        self._bricks: List[Brick] = []
        self._score: Optional[Score] = None
        
        # Game state
        self._running = False
        self._clock = pygame.time.Clock()
        
        # Initialize game objects
        self._initialize_game_objects()

    def _initialize_game_objects(self) -> None:
        """Initialize all game objects including ball, paddle, bricks, and score."""
        # Create the ball
        self._ball = Ball(
            x=self._screen_width // 2,
            y=self._screen_height // 2,
            radius=10.0,
            velocity_x=3.0,
            velocity_y=-3.0
        )
        
        # Create the paddle
        self._paddle = Paddle(
            x=self._screen_width // 2,
            y=self._screen_height - 50,
            width=80.0,
            height=10.0,
            speed=5.0
        )
        
        # Create bricks
        self._bricks = []
        brick_rows = 5
        brick_cols = 10
        brick_width = 60.0
        brick_height = 20.0
        brick_padding = 5.0
        start_x = (self._screen_width - (brick_cols * (brick_width + brick_padding))) // 2
        start_y = 50
        
        colors = [(255, 0, 0), (255, 165, 0), (255, 255, 0), (0, 255, 0), (0, 0, 255)]
        
        for row in range(brick_rows):
            for col in range(brick_cols):
                x = start_x + col * (brick_width + brick_padding) + brick_width / 2
                y = start_y + row * (brick_height + brick_padding) + brick_height / 2
                brick = Brick(x, y, brick_width, brick_height, colors[row])
                self._bricks.append(brick)
        
        # Create the score tracker
        self._score = Score()

    def _handle_events(self) -> None:
        """Handle Pygame events including user input."""
        for event in pygame.event.get():
            if event.type == pygame.QUIT:
                self._running = False

    def _handle_input(self) -> None:
        """Handle keyboard input for paddle movement."""
        keys = pygame.key.get_pressed()
        if keys[pygame.K_LEFT] or keys[pygame.K_a]:
            self._paddle.move_left()
        if keys[pygame.K_RIGHT] or keys[pygame.K_d]:
            self._paddle.move_right(self._screen_width)

    def _update(self) -> None:
        """Update game state including ball position and collision detection."""
        if not self._ball or not self._paddle or not self._score:
            return
            
        # Move the ball
        self._ball.move()
        
        # Handle wall collisions
        if self._ball.x - self._ball.radius <= 0 or self._ball.x + self._ball.radius >= self._screen_width:
            self._ball.bounce(horizontal=True)
        if self._ball.y - self._ball.radius <= 0:
            self._ball.bounce(vertical=True)
            
        # Handle paddle collision
        if check_ball_paddle_collision(self._ball, self._paddle):
            self._ball.bounce(vertical=True)
            
        # Handle brick collisions
        for brick in self._bricks:
            if not brick.destroyed and check_ball_brick_collision(self._ball, brick):
                brick.destroy()
                self._ball.bounce(vertical=True)
                break  # Only one collision per frame
                
        # Check if ball went below the paddle (lose condition)
        if self._ball.y > self._screen_height:
            # Reset ball position
            self._ball.x = self._screen_width // 2
            self._ball.y = self._screen_height // 2
            self._ball.velocity_x = 3.0
            self._ball.velocity_y = -3.0
            
        # Update score
        self._score.update(self._bricks)

    def _render(self) -> None:
        """Render all game objects to the screen."""
        # Fill the screen with black
        self._screen.fill((0, 0, 0))
        
        # Draw the ball
        if self._ball:
            pygame.draw.circle(
                self._screen,
                (255, 255, 255),
                (int(self._ball.x), int(self._ball.y)),
                int(self._ball.radius)
            )
            
        # Draw the paddle
        if self._paddle:
            paddle_rect = pygame.Rect(
                int(self._paddle.x - self._paddle.width / 2),
                int(self._paddle.y - self._paddle.height / 2),
                int(self._paddle.width),
                int(self._paddle.height)
            )
            pygame.draw.rect(self._screen, (255, 255, 255), paddle_rect)
            
        # Draw the bricks
        for brick in self._bricks:
            if not brick.destroyed:
                brick_rect = pygame.Rect(
                    int(brick.x - brick.width / 2),
                    int(brick.y - brick.height / 2),
                    int(brick.width),
                    int(brick.height)
                )
                pygame.draw.rect(self._screen, brick.color, brick_rect)
                
        # Draw the score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self._score.current_score}", True, (255, 255, 255))
        self._screen.blit(score_text, (10, 10))
        
        # Draw win/loss message if game ended
        if self._score.is_win():
            win_text = font.render("You Win!", True, (0, 255, 0))
            text_rect = win_text.get_rect(center=(self._screen_width//2, self._screen_height//2))
            self._screen.blit(win_text, text_rect)
            
        # Update the display
        pygame.display.flip()

    def run(self) -> None:
        """
        Run the main game loop.

        This method starts the game loop and continues until the game is quit.
        It handles events, updates game state, and renders the display each frame.
        """
        self._running = True
        
        while self._running:
            self._handle_events()
            self._handle_input()
            self._update()
            self._render()
            
            # Control the frame rate
            self._clock.tick(60)
            
        # Quit Pygame when the game loop ends
        pygame.quit()