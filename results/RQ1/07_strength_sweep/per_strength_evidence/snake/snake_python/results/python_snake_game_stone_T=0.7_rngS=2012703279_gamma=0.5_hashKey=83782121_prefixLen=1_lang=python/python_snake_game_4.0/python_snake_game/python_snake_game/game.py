"""
Game orchestration module for the Python Snake Game.

This module implements the main game loop and orchestrates the interaction
between the snake, food, and collision detection systems.
"""

import pygame
from typing import Tuple
from .snake import Snake
from .food import Food
from .collision import Collision


class Game:
    """
    Main game class that manages the game loop and interactions.
    
    This class orchestrates the game state, handles user input,
    updates game objects, and determines game outcomes.
    """

    def __init__(self, window_width: int = 800, window_height: int = 600, grid_size: int = 10):
        """
        Initialize the game with specified dimensions and grid size.
        
        Args:
            window_width: Width of the game window in pixels
            window_height: Height of the game window in pixels
            grid_size: Size of each grid cell in pixels
        """
        self._window_width = window_width
        self._window_height = window_height
        self._grid_size = grid_size
        
        # Initialize game objects
        self._snake = Snake()
        self._food = Food(grid_size, window_width, window_height)
        self._collision = Collision()
        
        # Game state
        self._score = 0
        self._game_over = False
        
        # Initialize pygame display
        pygame.display.set_caption("Python Snake Game")
        self._screen = pygame.display.set_mode((window_width, window_height))
        
        # Clock for controlling game speed
        self._clock = pygame.time.Clock()

    def _handle_input(self) -> None:
        """
        Handle user input for changing snake direction.
        
        Processes keyboard events to change the snake's direction
        while preventing invalid reversals.
        """
        for event in pygame.event.get():
            if event.type == pygame.QUIT:
                self._game_over = True
            elif event.type == pygame.KEYDOWN:
                if event.key == pygame.K_UP:
                    self._snake.change_direction("UP")
                elif event.key == pygame.K_DOWN:
                    self._snake.change_direction("DOWN")
                elif event.key == pygame.K_LEFT:
                    self._snake.change_direction("LEFT")
                elif event.key == pygame.K_RIGHT:
                    self._snake.change_direction("RIGHT")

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
        
        # Check for food collision
        if self._collision.check_food_collision(self._snake, self._food):
            self._snake.grow()
            self._score += 10
            self._food.generate_food(self._snake.segments)
        
        # Check for self collision
        if self._collision.check_self_collision(self._snake):
            self._game_over = True
            
        # Check for boundary collision
        if self._collision.check_boundary_collision(
            self._snake, 
            self._window_width, 
            self._window_height, 
            self._grid_size
        ):
            self._game_over = True

    def _draw_game_objects(self) -> None:
        """
        Draw all game objects on the screen.
        
        Renders the snake, food, and score onto the game window.
        """
        # Fill the screen with black background
        self._screen.fill((0, 0, 0))
        
        # Draw snake
        for segment in self._snake.segments:
            pygame.draw.rect(
                self._screen, 
                (0, 255, 0),  # Green color
                pygame.Rect(segment[0], segment[1], self._grid_size, self._grid_size)
            )
        
        # Draw food
        if not self._food.is_eaten:
            pygame.draw.rect(
                self._screen, 
                (255, 0, 0),  # Red color
                pygame.Rect(self._food.position[0], self._food.position[1], self._grid_size, self._grid_size)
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
        
        Controls the game execution flow, handles input, updates state,
        renders graphics, and returns game outcome.
        
        Returns:
            A string indicating the game result ("quit" or "game_over")
        """
        running = True
        
        # Generate initial food
        self._food.generate_food(self._snake.segments)
        
        while running and not self._game_over:
            self._handle_input()
            self._update_game_state()
            self._draw_game_objects()
            
            # Control game speed (60 FPS)
            self._clock.tick(60)
            
            # Check for quit event
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    running = False
                    
        # Handle game over state
        if self._game_over:
            # Display game over message
            font = pygame.font.Font(None, 72)
            game_over_text = font.render("GAME OVER", True, (255, 255, 255))
            text_rect = game_over_text.get_rect(center=(self._window_width//2, self._window_height//2))
            
            self._screen.blit(game_over_text, text_rect)
            pygame.display.flip()
            
            # Wait a bit before quitting
            pygame.time.wait(2000)
            
        return "game_over" if self._game_over else "quit"

    def reset_game(self) -> None:
        """
        Reset the game to its initial state.
        
        Clears the score, resets the snake, generates new food,
        and sets the game state back to active.
        """
        self._snake.reset()
        self._score = 0
        self._game_over = False
        self._food.generate_food(self._snake.segments)