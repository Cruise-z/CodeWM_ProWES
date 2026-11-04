"""
Game lifecycle orchestration for the brick breaker game.

This module handles the main game loop, coordinating the movement of
entities, checking for collisions, and managing the game state.
"""

import pygame
from typing import List, Tuple
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import (
    check_collision,
    handle_ball_paddle_collision,
    handle_ball_brick_collision,
    handle_wall_collision
)
from .score import Score


class Game:
    """
    Main game class that orchestrates the brick breaker gameplay.
    
    This class manages the game loop, updates game entities, handles
    collisions, and tracks the score and game state.
    """

    def __init__(self, screen_width: int = 800, screen_height: int = 600):
        """
        Initialize the game with default settings.
        
        Args:
            screen_width: Width of the game screen
            screen_height: Height of the game screen
        """
        self.screen_width = screen_width
        self.screen_height = screen_height
        
        # Initialize Pygame
        pygame.init()
        
        # Create the game window
        self.screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Brick Breaker")
        
        # Clock for controlling frame rate
        self.clock = pygame.time.Clock()
        
        # Initialize game entities
        self.ball = Ball(
            position=(screen_width // 2, screen_height // 2),
            velocity=(4, -4)
        )
        
        self.paddle = Paddle(
            position=(screen_width // 2 - 50, screen_height - 50)
        )
        
        # Create bricks - 10 rows, 8 columns
        self.bricks: List[Brick] = []
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        start_x = brick_padding
        start_y = 50
        
        for row in range(10):
            for col in range(8):
                brick_x = start_x + col * (brick_width + brick_padding)
                brick_y = start_y + row * (brick_height + brick_padding)
                
                # Alternate brick colors for visual appeal
                if row % 2 == 0:
                    color = (255, 0, 0)  # Red
                else:
                    color = (0, 255, 0)  # Green
                    
                self.bricks.append(Brick(
                    position=(brick_x, brick_y),
                    width=brick_width,
                    height=brick_height,
                    color=color
                ))
        
        # Initialize score
        self.score = Score()
        self.score.set_total_bricks(len(self.bricks))
        
        # Game state
        self.running = True
        self.balls_lost = 0
        self.max_lives = 3

    def run(self) -> None:
        """
        Run the main game loop.
        
        This method controls the flow of the game, updating entities,
        checking for collisions, and handling events until the game ends.
        """
        while self.running and not self._check_game_end():
            # Handle events
            self._handle_events()
            
            # Update game state
            self._update()
            
            # Render the game
            self._render()
            
            # Control frame rate
            self.clock.tick(60)

    def _handle_events(self) -> None:
        """
        Handle user input events.
        
        Processes keyboard input to move the paddle and quit the game.
        """
        for event in pygame.event.get():
            if event.type == pygame.QUIT:
                self.running = False

    def _update(self) -> None:
        """
        Update all game entities and check for collisions.
        
        This method moves the ball and paddle, checks for collisions
        between entities, and updates the score accordingly.
        """
        # Move the paddle
        keys = pygame.key.get_pressed()
        if keys[pygame.K_LEFT]:
            self.paddle.move(-1)
        if keys[pygame.K_RIGHT]:
            self.paddle.move(1)
            
        # Constrain paddle to screen bounds
        self.paddle.constrain_to_bounds(self.screen_width)
        
        # Move the ball
        self.ball.move()
        
        # Check wall collisions
        wall_collisions = handle_wall_collision(
            self.ball.rect,
            self.screen_width,
            self.screen_height
        )
        
        # Handle wall collisions
        if wall_collisions['left'] or wall_collisions['right']:
            self.ball.bounce(horizontal=True)
        if wall_collisions['top']:
            self.ball.bounce(vertical=True)
        if wall_collisions['bottom']:
            # Ball lost - reset position and increment counter
            self.balls_lost += 1
            self.ball = Ball(
                position=(self.screen_width // 2, self.screen_height // 2),
                velocity=(4, -4)
            )
        
        # Check paddle collision
        if handle_ball_paddle_collision(self.ball.rect, self.paddle.rect):
            # Calculate bounce angle based on where ball hits paddle
            paddle_center = self.paddle.rect.centerx
            ball_center = self.ball.rect.centerx
            diff = ball_center - paddle_center
            
            # Adjust vertical velocity based on where ball hits paddle
            self.ball.velocity[1] = -abs(self.ball.velocity[1])  # Always bounce up
            self.ball.velocity[0] = diff * 0.1  # Horizontal speed based on hit position
            
        # Check brick collisions
        for brick in self.bricks:
            if not brick.destroyed:
                if handle_ball_brick_collision(self.ball.rect, brick.rect):
                    brick.destroy()
                    self.ball.bounce(vertical=True)
                    break  # Only one collision per frame
        
        # Update score
        self.score.update(self.bricks)

    def _render(self) -> None:
        """
        Render all game elements to the screen.
        
        Draws the ball, paddle, bricks, and score onto the game window.
        """
        # Fill the screen with black
        self.screen.fill((0, 0, 0))
        
        # Draw the paddle
        pygame.draw.rect(
            self.screen,
            self.paddle.color,
            self.paddle.rect
        )
        
        # Draw the ball
        pygame.draw.circle(
            self.screen,
            self.ball.color,
            (int(self.ball.position[0]), int(self.ball.position[1])),
            self.ball.radius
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
        score_text = font.render(f"Score: {self.score.current_score}", True, (255, 255, 255))
        self.screen.blit(score_text, (10, 10))
        
        # Draw lives
        lives_text = font.render(f"Lives: {self.max_lives - self.balls_lost}", True, (255, 255, 255))
        self.screen.blit(lives_text, (10, 50))
        
        # Update the display
        pygame.display.flip()

    def _check_game_end(self) -> bool:
        """
        Check if the game has ended.
        
        Determines whether the player has won or lost based on
        brick destruction and ball losses.
        
        Returns:
            True if the game has ended, False otherwise
        """
        if self.score.is_win():
            print("Congratulations! You've broken all the bricks!")
            return True
        elif self.score.is_loss(self.balls_lost, self.max_lives):
            print("Game Over! You've lost all your lives.")
            return True
        return False