"""
Game lifecycle orchestration for the Brick Breaker game.

This module manages the main game loop, coordinates game entities,
and handles the overall game state and flow.
"""

import pygame
from typing import List, Tuple
from .ball import Ball
from .paddle import Paddle
from .brick import Brick
from .collision import check_collision
from .score import Score


class Game:
    """
    Main game class that orchestrates the Brick Breaker gameplay.
    
    This class manages the game loop, updates game state, and handles
    interactions between game entities.
    """
    
    def __init__(self, 
                 screen_width: int = 800, 
                 screen_height: int = 600,
                 paddle_speed: float = 8.0,
                 ball_speed_x: float = 5.0,
                 ball_speed_y: float = -5.0):
        """
        Initialize the game with default parameters.
        
        Args:
            screen_width: Width of the game window (default: 800)
            screen_height: Height of the game window (default: 600)
            paddle_speed: Speed of the paddle movement (default: 8.0)
            ball_speed_x: Initial horizontal speed of the ball (default: 5.0)
            ball_speed_y: Initial vertical speed of the ball (default: -5.0)
        """
        # Initialize Pygame
        pygame.init()
        
        # Screen setup
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Brick Breaker")
        
        # Game objects
        self.ball = Ball(
            x=screen_width // 2,
            y=screen_height // 2,
            speed_x=ball_speed_x,
            speed_y=ball_speed_y
        )
        
        self.paddle = Paddle(
            x=screen_width // 2 - 40,
            y=screen_height - 30,
            speed=paddle_speed
        )
        
        # Create bricks - 10 rows of 8 bricks
        self.bricks: List[Brick] = []
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        start_x = (screen_width - (8 * (brick_width + brick_padding))) // 2
        start_y = 50
        
        for row in range(10):
            for col in range(8):
                x = start_x + col * (brick_width + brick_padding)
                y = start_y + row * (brick_height + brick_padding)
                # Alternate colors for visual appeal
                points = 10 if row < 5 else 20
                self.bricks.append(Brick(x, y, brick_width, brick_height, points))
        
        # Score tracking
        self.score = Score()
        self.score.set_total_bricks(len(self.bricks))
        
        # Game state
        self.running = False
        self.clock = pygame.time.Clock()
        
    def run(self) -> None:
        """
        Run the main game loop.
        
        This method initializes the game state and enters the main loop
        where events are processed, game objects are updated, and the
        display is refreshed.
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
                self.paddle.move('left', self.screen_width)
            if keys[pygame.K_RIGHT]:
                self.paddle.move('right', self.screen_width)
                
            # Update game objects
            self._update_game_state()
            
            # Render everything
            self._render()
            
            # Control game speed
            self.clock.tick(60)
            
        pygame.quit()
        
    def _update_game_state(self) -> None:
        """
        Update the state of all game objects.
        
        This method handles ball movement, collision detection,
        and updating the score when bricks are destroyed.
        """
        # Move the ball
        self.ball.move()
        
        # Ball collision with walls
        if self.ball.x - self.ball.radius <= 0 or self.ball.x + self.ball.radius >= self.screen_width:
            self.ball.bounce('horizontal')
        if self.ball.y - self.ball.radius <= 0:
            self.ball.bounce('vertical')
            
        # Ball collision with paddle
        if check_collision(self.ball.get_rect(), self.paddle.get_rect()):
            self.ball.bounce('vertical')
            
        # Ball collision with bricks
        for brick in self.bricks:
            if not brick.destroyed and check_collision(self.ball.get_rect(), brick.get_rect()):
                brick.destroy()
                self.ball.bounce('vertical')
                self.score.update(brick.points)
                self.score.increment_bricks_destroyed()
                break
                
        # Check if ball went below the paddle (lose condition)
        if self.ball.y > self.screen_height:
            # Reset ball position
            self.ball.x = self.screen_width // 2
            self.ball.y = self.screen_height // 2
            self.ball.speed_x = abs(self.ball.speed_x)  # Ensure it moves right
            self.ball.speed_y = -abs(self.ball.speed_y)  # Ensure it moves up
            
    def _render(self) -> None:
        """
        Render all game elements to the screen.
        
        This method clears the screen and draws all game objects
        including the ball, paddle, bricks, and score.
        """
        # Clear screen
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
            (0, 255, 0),
            (int(self.paddle.x), int(self.paddle.y), int(self.paddle.width), int(self.paddle.height))
        )
        
        # Draw bricks
        for brick in self.bricks:
            if not brick.destroyed:
                pygame.draw.rect(
                    self.screen,
                    (255, 0, 0),
                    (int(brick.x), int(brick.y), int(brick.width), int(brick.height))
                )
        
        # Draw score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self.score.get_score()}", True, (255, 255, 255))
        self.screen.blit(score_text, (10, 10))
        
        # Draw bricks destroyed
        bricks_text = font.render(f"Bricks: {self.score.get_bricks_destroyed()}/{self.score._total_bricks}", True, (255, 255, 255))
        self.screen.blit(bricks_text, (10, 50))
        
        # Update display
        pygame.display.flip()
        
    def get_ball(self) -> Ball:
        """
        Get the game's ball object.
        
        Returns:
            Ball: The game's ball instance
        """
        return self.ball
        
    def get_paddle(self) -> Paddle:
        """
        Get the game's paddle object.
        
        Returns:
            Paddle: The game's paddle instance
        """
        return self.paddle
        
    def get_bricks(self) -> List[Brick]:
        """
        Get all bricks in the game.
        
        Returns:
            List[Brick]: List of all bricks in the game
        """
        return self.bricks
        
    def get_score(self) -> Score:
        """
        Get the game's score object.
        
        Returns:
            Score: The game's score instance
        """
        return self.score