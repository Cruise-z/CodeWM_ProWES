"""
Game orchestration module for the Python Snake Game.

This module implements the main game loop and orchestrates the interaction
between the snake, food, and collision detection systems.
"""

from typing import Tuple, Optional
import pygame
from .snake import Snake
from .food import Food
from .collision import Collision


class Game:
    """
    Main game class that orchestrates the Snake game lifecycle.
    
    This class manages the game state, handles user input, updates game objects,
    and controls the main game loop.
    """

    def __init__(self, screen_width: int = 800, screen_height: int = 600, 
                 grid_width: int = 40, grid_height: int = 30) -> None:
        """
        Initialize the Game instance.
        
        Args:
            screen_width: Width of the game screen in pixels
            screen_height: Height of the game screen in pixels
            grid_width: Number of horizontal grid cells
            grid_height: Number of vertical grid cells
        """
        self._screen_width = screen_width
        self._screen_height = screen_height
        self._grid_width = grid_width
        self._grid_height = grid_height
        self._segment_size = 20
        
        # Initialize game objects
        initial_snake_pos = (self._grid_width // 2 * self._segment_size,
                           self._grid_height // 2 * self._segment_size)
        self._snake = Snake(initial_snake_pos, self._segment_size)
        self._food = Food((self._grid_width, self._grid_height), self._segment_size)
        self._collision = Collision()
        
        # Game state
        self._score = 0
        self._game_over = False
        self._clock = pygame.time.Clock()
        
        # Initialize pygame display
        pygame.display.set_caption("Python Snake Game")
        self._screen = pygame.display.set_mode((self._screen_width, self._screen_height))

    def _handle_input(self) -> None:
        """
        Handle user input for controlling the snake.
        
        Processes keyboard events to change the snake's direction.
        """
        for event in pygame.event.get():
            if event.type == pygame.QUIT:
                self._game_over = True
            elif event.type == pygame.KEYDOWN:
                if event.key == pygame.K_UP:
                    self._snake.change_direction((0, -1))
                elif event.key == pygame.K_DOWN:
                    self._snake.change_direction((0, 1))
                elif event.key == pygame.K_LEFT:
                    self._snake.change_direction((-1, 0))
                elif event.key == pygame.K_RIGHT:
                    self._snake.change_direction((1, 0))

    def _update_game_state(self) -> None:
        """
        Update the game state for one frame.
        
        This includes moving the snake, checking for collisions,
        and handling food consumption.
        """
        if self._game_over:
            return
            
        # Move the snake
        self._snake.move()
        
        # Check for collisions
        # Boundary collision
        if self._collision.check_snake_boundary_collision(
            self._snake, (self._screen_width, self._screen_height)
        ):
            self._game_over = True
            
        # Self collision
        if self._collision.check_snake_self_collision(self._snake):
            self._game_over = True
            
        # Food collision
        if self._collision.check_snake_food_collision(self._snake, self._food):
            self._snake.grow()
            self._score += 1
            self._food.generate_food(self._snake.segments)

    def _draw_game_objects(self) -> None:
        """
        Draw all game objects to the screen.
        
        Renders the snake, food, and score display.
        """
        # Fill the screen with black background
        self._screen.fill((0, 0, 0))
        
        # Draw snake
        for segment in self._snake.segments:
            pygame.draw.rect(
                self._screen,
                (0, 255, 0),
                pygame.Rect(segment[0], segment[1], self._segment_size, self._segment_size)
            )
        
        # Draw food
        food_pos = self._food.get_position()
        pygame.draw.rect(
            self._screen,
            (255, 0, 0),
            pygame.Rect(food_pos[0], food_pos[1], self._segment_size, self._segment_size)
        )
        
        # Draw score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self._score}", True, (255, 255, 255))
        self._screen.blit(score_text, (10, 10))
        
        # Update display
        pygame.display.flip()

    def run_game(self) -> str:
        """
        Run the main game loop.
        
        Controls the flow of the game, including input handling,
        game state updates, and rendering.
        
        Returns:
            A string indicating the outcome of the game ('game_over')
        """
        # Main game loop
        while not self._game_over:
            self._handle_input()
            self._update_game_state()
            self._draw_game_objects()
            self._clock.tick(10)  # Control game speed (10 FPS)
            
        # Game over screen
        self._screen.fill((0, 0, 0))
        font = pygame.font.Font(None, 72)
        game_over_text = font.render("GAME OVER", True, (255, 255, 255))
        score_text = font.render(f"Final Score: {self._score}", True, (255, 255, 255))
        
        # Center the text
        game_over_rect = game_over_text.get_rect(center=(self._screen_width//2, self._screen_height//2 - 50))
        score_rect = score_text.get_rect(center=(self._screen_width//2, self._screen_height//2 + 50))
        
        self._screen.blit(game_over_text, game_over_rect)
        self._screen.blit(score_text, score_rect)
        pygame.display.flip()
        
        # Wait for a moment before returning
        pygame.time.wait(2000)
        
        return "game_over"