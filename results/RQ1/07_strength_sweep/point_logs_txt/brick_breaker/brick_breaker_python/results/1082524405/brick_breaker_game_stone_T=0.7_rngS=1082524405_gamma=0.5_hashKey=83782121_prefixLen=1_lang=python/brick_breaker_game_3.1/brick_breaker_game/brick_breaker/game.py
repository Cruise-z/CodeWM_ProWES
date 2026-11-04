"""
Game lifecycle orchestration for the Brick Breaker game.

This module defines the main Game class that coordinates the game's
lifecycle, including initialization, updating game state, and rendering.
"""

import pygame
from typing import List, Tuple
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import check_collision, check_paddle_collision, handle_ball_brick_collision, handle_ball_paddle_collision
from .score import Score


class Game:
    """
    Main game class that orchestrates the Brick Breaker gameplay.
    
    This class manages the game loop, updates game state, handles
    collisions, and controls the overall flow of the game.
    """

    def __init__(self, width: int = 800, height: int = 600) -> None:
        """
        Initialize a new Game instance.
        
        Args:
            width (int): The width of the game window (default: 800).
            height (int): The height of the game window (default: 600).
        """
        # Initialize pygame
        pygame.init()
        
        # Game window settings
        self.width = width
        self.height = height
        self.screen = pygame.display.set_mode((width, height))
        pygame.display.set_caption("Brick Breaker")
        
        # Game clock for consistent frame rate
        self.clock = pygame.time.Clock()
        
        # Game entities
        self.ball = Ball(x=width // 2, y=height - 50)
        self.paddle = Paddle(x=width // 2 - 50, y=height - 30)
        self.bricks: List[Brick] = []
        self.score = Score()
        
        # Game state
        self.running = False
        
        # Initialize bricks
        self._initialize_bricks()

    def _initialize_bricks(self) -> None:
        """
        Create and position the bricks at the top of the screen.
        """
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        rows = 5
        cols = 10
        
        # Calculate starting position to center the brick wall
        total_width = cols * (brick_width + brick_padding) - brick_padding
        start_x = (self.width - total_width) // 2
        start_y = 50
        
        # Create bricks
        for row in range(rows):
            for col in range(cols):
                x = start_x + col * (brick_width + brick_padding)
                y = start_y + row * (brick_height + brick_padding)
                
                # Assign different point values based on row
                points = (rows - row) * 10
                
                self.bricks.append(Brick(x, y, brick_width, brick_height, points))

    def run(self) -> None:
        """
        Run the main game loop.
        
        This method handles the game's execution cycle, including
        event processing, state updates, and rendering.
        """
        self.running = True
        
        while self.running:
            # Handle events
            self._handle_events()
            
            # Update game state
            self._update()
            
            # Render everything
            self._draw()
            
            # Control frame rate
            self.clock.tick(60)

    def _handle_events(self) -> None:
        """
        Process Pygame events.
        """
        for event in pygame.event.get():
            if event.type == pygame.QUIT:
                self.running = False

    def _update(self) -> None:
        """
        Update game state for the current frame.
        
        This includes moving the ball and paddle, checking collisions,
        and updating the score.
        """
        # Move the ball
        self.ball.move()
        
        # Move the paddle (simple AI for demo purposes)
        # In a real game, this would be controlled by player input
        self._move_paddle_auto()
        
        # Check collisions
        self._check_collisions()
        
        # Clamp paddle to screen bounds
        self.paddle.clamp_to_bounds(0, self.width)
        
        # Check if ball is out of bounds (lose a life)
        if self.ball.y > self.height:
            self.score.lose_life()
            if not self.score.is_game_over():
                # Reset ball position
                self.ball.set_position(self.width // 2, self.height - 50)
                self.ball.set_velocity(0, 0)  # Stop ball temporarily
                # Start ball with a random angle
                import math
                import random
                angle = random.uniform(math.pi/4, 3*math.pi/4)
                self.ball.set_velocity(
                    self.ball.speed * math.cos(angle),
                    -self.ball.speed * math.sin(angle)
                )
            else:
                # Game over
                self.running = False

    def _move_paddle_auto(self) -> None:
        """
        Simple automatic paddle movement for demonstration.
        
        This simulates a basic AI that follows the ball.
        """
        # Simple AI: move paddle towards ball
        if self.ball.x < self.paddle.x + self.paddle.width / 2:
            self.paddle.move(-1)
        elif self.ball.x > self.paddle.x + self.paddle.width / 2:
            self.paddle.move(1)
        else:
            self.paddle.move(0)

    def _check_collisions(self) -> None:
        """
        Check for collisions between game objects.
        """
        # Check ball-brick collisions
        for brick in self.bricks:
            if not brick.is_destroyed() and check_collision(self.ball, brick):
                handle_ball_brick_collision(self.ball, brick)
                self.score.add_points(brick.get_points())
                break  # Only process one collision per frame for simplicity
        
        # Check ball-paddle collision
        if check_paddle_collision(self.ball, self.paddle):
            handle_ball_paddle_collision(self.ball, self.paddle)

    def _draw(self) -> None:
        """
        Draw all game objects to the screen.
        """
        # Fill screen with black
        self.screen.fill((0, 0, 0))
        
        # Draw ball
        pygame.draw.circle(
            self.screen,
            (255, 255, 255),
            (int(self.ball.x), int(self.ball.y)),
            int(self.ball.radius)
        )
        
        # Draw paddle
        pygame.draw.rect(
            self.screen,
            (255, 255, 255),
            (
                int(self.paddle.x),
                int(self.paddle.y),
                int(self.paddle.width),
                int(self.paddle.height)
            )
        )
        
        # Draw bricks
        for brick in self.bricks:
            if not brick.is_destroyed():
                pygame.draw.rect(
                    self.screen,
                    (255, 0, 0),
                    (
                        int(brick.x),
                        int(brick.y),
                        int(brick.width),
                        int(brick.height)
                    )
                )
        
        # Draw score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self.score.get_score()}", True, (255, 255, 255))
        self.screen.blit(score_text, (10, 10))
        
        # Draw lives
        lives_text = font.render(f"Lives: {self.score.get_lives()}", True, (255, 255, 255))
        self.screen.blit(lives_text, (10, 50))
        
        # Update display
        pygame.display.flip()
        
        # Check win condition
        if self.score.is_win(self.bricks):
            self.running = False
            print("You Win!")
            return
            
        # Check game over condition
        if self.score.is_game_over():
            self.running = False
            print("Game Over!")
            return