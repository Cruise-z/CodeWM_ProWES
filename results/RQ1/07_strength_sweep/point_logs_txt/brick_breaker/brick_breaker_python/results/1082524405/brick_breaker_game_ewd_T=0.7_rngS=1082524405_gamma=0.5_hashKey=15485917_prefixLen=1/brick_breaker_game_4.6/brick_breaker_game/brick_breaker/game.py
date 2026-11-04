"""
Game lifecycle orchestration for the brick breaker game.

This module defines the main Game class which orchestrates the game loop,
manages game entities, and handles the overall game state.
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
    Main game class that orchestrates the brick breaker gameplay.
    
    This class manages the game loop, initializes game components,
    handles user input, updates game state, and renders the game world.
    """

    def __init__(self, screen_width: int = 800, screen_height: int = 600) -> None:
        """
        Initialize the game with default screen dimensions.
        
        Args:
            screen_width: Width of the game screen (default: 800)
            screen_height: Height of the game screen (default: 600)
        """
        # Initialize pygame
        pygame.init()
        
        # Game window setup
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Brick Breaker")
        
        # Game clock for controlling frame rate
        self.clock = pygame.time.Clock()
        
        # Game state
        self.running = False
        
        # Initialize game entities
        self.ball = Ball(screen_width // 2, screen_height - 50)
        self.paddle = Paddle(screen_width // 2, screen_height - 20)
        
        # Create bricks - 8 rows, 10 columns
        self.bricks: List[Brick] = []
        brick_width = 75
        brick_height = 20
        brick_padding = 5
        start_x = (screen_width - (10 * (brick_width + brick_padding))) // 2
        start_y = 50
        
        colors = [
            (255, 0, 0),    # Red
            (255, 165, 0),  # Orange
            (255, 255, 0),  # Yellow
            (0, 255, 0),    # Green
            (0, 0, 255),    # Blue
            (75, 0, 130),   # Indigo
            (238, 130, 238), # Violet
            (255, 192, 203)  # Pink
        ]
        
        for row in range(8):
            for col in range(10):
                x = start_x + col * (brick_width + brick_padding)
                y = start_y + row * (brick_height + brick_padding)
                brick = Brick(x, y, brick_width, brick_height, colors[row])
                self.bricks.append(brick)
        
        # Initialize score system
        self.score = Score()
        
        # Game state flags
        self.game_won = False
        self.game_lost = False

    def _handle_events(self) -> None:
        """
        Handle pygame events including user input and window closing.
        """
        for event in pygame.event.get():
            if event.type == pygame.QUIT:
                self.running = False

    def _update(self) -> None:
        """
        Update game state including ball movement, collisions, and score.
        """
        if self.game_won or self.game_lost:
            return
            
        # Move the ball
        self.ball.move()
        
        # Move the paddle
        keys = pygame.key.get_pressed()
        if keys[pygame.K_LEFT]:
            self.paddle.move(-1)
        if keys[pygame.K_RIGHT]:
            self.paddle.move(1)
            
        # Keep paddle within screen bounds
        paddle_left, _, paddle_right, _ = self.paddle.get_bounds()
        if paddle_left < 0:
            self.paddle.set_position(self.paddle.width // 2, self.paddle.y)
        elif paddle_right > self.screen_width:
            self.paddle.set_position(self.screen_width - self.paddle.width // 2, self.paddle.y)
        
        # Check wall collisions
        if self.ball.x - self.ball.radius <= 0 or self.ball.x + self.ball.radius >= self.screen_width:
            self.ball.bounce(horizontal=True)
        if self.ball.y - self.ball.radius <= 0:
            self.ball.bounce(vertical=True)
        
        # Check if ball falls below screen
        if self.ball.y > self.screen_height:
            self.game_lost = True
        
        # Check paddle collision
        ball_rect = self.ball.rect
        paddle_rect = self.paddle.rect
        if check_collision(ball_rect, paddle_rect):
            horizontal_bounce, vertical_bounce = handle_ball_paddle_collision(ball_rect, paddle_rect)
            if vertical_bounce:
                self.ball.bounce(vertical=True)
        
        # Check brick collisions
        for brick in self.bricks:
            if brick.is_destroyed():
                continue
                
            brick_rect = brick.rect
            if check_collision(ball_rect, brick_rect):
                # Determine collision response
                horizontal_bounce, vertical_bounce = handle_ball_brick_collision(ball_rect, brick_rect)
                if horizontal_bounce or vertical_bounce:
                    self.ball.bounce(horizontal=horizontal_bounce, vertical=vertical_bounce)
                brick.destroy()
                break  # Only handle one collision per frame
        
        # Update score
        self.score.update(self.bricks)
        
        # Check win condition
        if self.score.is_game_won(self.bricks):
            self.game_won = True
        
        # Check lose condition
        if self.score.is_game_lost(self.ball.y, self.screen_height):
            self.game_lost = True

    def _draw(self) -> None:
        """
        Render all game elements to the screen.
        """
        # Fill screen with black
        self.screen.fill((0, 0, 0))
        
        # Draw ball
        pygame.draw.circle(
            self.screen,
            (255, 255, 255),
            (int(self.ball.x), int(self.ball.y)),
            self.ball.radius
        )
        
        # Draw paddle
        pygame.draw.rect(
            self.screen,
            (255, 255, 255),
            self.paddle.rect
        )
        
        # Draw bricks
        for brick in self.bricks:
            if not brick.is_destroyed():
                pygame.draw.rect(
                    self.screen,
                    brick.color,
                    brick.rect
                )
        
        # Draw score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self.score.get_score()}", True, (255, 255, 255))
        self.screen.blit(score_text, (10, 10))
        
        # Draw win/lose messages
        if self.game_won:
            win_font = pygame.font.Font(None, 72)
            win_text = win_font.render("YOU WIN!", True, (0, 255, 0))
            text_rect = win_text.get_rect(center=(self.screen_width//2, self.screen_height//2))
            self.screen.blit(win_text, text_rect)
        elif self.game_lost:
            lose_font = pygame.font.Font(None, 72)
            lose_text = lose_font.render("GAME OVER", True, (255, 0, 0))
            text_rect = lose_text.get_rect(center=(self.screen_width//2, self.screen_height//2))
            self.screen.blit(lose_text, text_rect)
        
        # Update display
        pygame.display.flip()

    def run(self) -> None:
        """
        Run the main game loop.
        
        This method initializes the game state and runs until the game ends.
        """
        self.running = True
        
        while self.running:
            self._handle_events()
            self._update()
            self._draw()
            
            # Control game speed
            self.clock.tick(60)
        
        # Clean up pygame
        pygame.quit()