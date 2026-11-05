"""
Game orchestration module for the Python Snake Game.

This module implements the main game lifecycle, handling the coordination
between the snake, food, and collision detection systems.
"""

from typing import Tuple, Optional
import pygame
from .snake import Snake
from .food import Food
from .collision import Collision


class Game:
    """
    Main game class that orchestrates the snake game lifecycle.
    
    This class manages the game state, handles user input, updates game objects,
    and determines game over conditions.
    """

    def __init__(self, screen_size: Tuple[int, int] = (800, 600),
                 initial_snake_position: Tuple[int, int] = (100, 100)) -> None:
        """
        Initialize the game with specified screen size and snake start position.
        
        Args:
            screen_size: Tuple of (width, height) for the game window
            initial_snake_position: Tuple of (x, y) for the snake's starting head position
        """
        self._screen_size = screen_size
        self._snake = Snake(initial_snake_position)
        self._food = Food((screen_size[0] // 20, screen_size[1] // 20))
        self._collision = Collision(screen_size)
        self._score = 0
        self._game_over = False
        self._clock = pygame.time.Clock()
        self._running = True
        
        # Game constants
        self._frame_rate = 10  # Frames per second
        
    def run_game(self) -> str:
        """
        Run the main game loop.
        
        Returns:
            String indicating the game result ('game_over' or 'quit')
        """
        pygame.init()
        screen = pygame.display.set_mode(self._screen_size)
        pygame.display.set_caption("Python Snake Game")
        
        while self._running:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    self._running = False
                elif event.type == pygame.KEYDOWN:
                    self._handle_keydown(event.key)
            
            if not self._game_over:
                self._update_game_state()
            
            self._render(screen)
            self._clock.tick(self._frame_rate)
        
        pygame.quit()
        return "game_over" if self._game_over else "quit"
    
    def _handle_keydown(self, key: int) -> None:
        """
        Handle keyboard input for controlling the snake.
        
        Args:
            key: The pygame key constant pressed
        """
        if key == pygame.K_UP:
            self._snake.change_direction((0, -1))
        elif key == pygame.K_DOWN:
            self._snake.change_direction((0, 1))
        elif key == pygame.K_LEFT:
            self._snake.change_direction((-1, 0))
        elif key == pygame.K_RIGHT:
            self._snake.change_direction((1, 0))
        elif key == pygame.K_ESCAPE:
            self._running = False
    
    def _update_game_state(self) -> None:
        """
        Update the game state for one frame.
        """
        # Move the snake
        self._snake.move()
        
        # Check for collisions
        head_pos = self._snake.head
        snake_segments = self._snake.segments
        
        # Wall collision
        if self._collision.check_wall_collision(head_pos):
            self._game_over = True
            return
            
        # Self collision
        if self._collision.check_self_collision(snake_segments):
            self._game_over = True
            return
            
        # Food collision
        if self._collision.check_food_collision(self._food.position, snake_segments):
            self._snake.grow()
            self._food.generate_food()
            self._score += 1
    
    def _render(self, screen: pygame.Surface) -> None:
        """
        Render the current game state to the screen.
        
        Args:
            screen: Pygame surface to draw on
        """
        screen.fill((0, 0, 0))  # Clear screen with black
        
        # Draw snake
        segment_size = self._snake.get_segment_size()
        for segment in self._snake.segments:
            pygame.draw.rect(
                screen,
                (0, 255, 0),  # Green color
                pygame.Rect(segment[0], segment[1], segment_size, segment_size)
            )
        
        # Draw food
        pygame.draw.rect(
            screen,
            (255, 0, 0),  # Red color
            pygame.Rect(self._food.position[0], self._food.position[1], 
                       self._food.size, self._food.size)
        )
        
        # Draw score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self._score}", True, (255, 255, 255))
        screen.blit(score_text, (10, 10))
        
        # Draw game over message if needed
        if self._game_over:
            game_over_font = pygame.font.Font(None, 72)
            game_over_text = game_over_font.render("GAME OVER", True, (255, 255, 255))
            text_rect = game_over_text.get_rect(center=(self._screen_size[0]//2, 
                                                       self._screen_size[1]//2))
            screen.blit(game_over_text, text_rect)
        
        pygame.display.flip()
    
    @property
    def score(self) -> int:
        """
        Get the current game score.
        
        Returns:
            The current score as an integer
        """
        return self._score
    
    @property
    def is_game_over(self) -> bool:
        """
        Check if the game is over.
        
        Returns:
            True if the game is over, False otherwise
        """
        return self._game_over