"""
Game orchestration module for the Python Snake Game.

This module implements the main game loop and orchestrates the
interaction between the snake, food, and collision detection systems.
"""

from typing import Tuple, Optional
import pygame
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


class Game:
    """
    Main game class that orchestrates the Snake game logic.
    
    This class manages the game loop, handles user input,
    updates game state, and renders the game components.
    """

    def __init__(self, 
                 screen_width: int = 800, 
                 screen_height: int = 600, 
                 grid_width: int = 40, 
                 grid_height: int = 30,
                 segment_size: int = 20) -> None:
        """
        Initialize a new Game instance.
        
        Args:
            screen_width: Width of the game window in pixels
            screen_height: Height of the game window in pixels
            grid_width: Width of the game grid in segments
            grid_height: Height of the game grid in segments
            segment_size: Size of each grid segment in pixels
        """
        # Game configuration
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.grid_width = grid_width
        self.grid_height = grid_height
        self.segment_size = segment_size
        
        # Game objects
        self.snake = Snake((grid_width // 2 * segment_size, grid_height // 2 * segment_size), segment_size)
        self.food = Food(grid_width, grid_height, segment_size)
        self.collision = Collision(grid_width, grid_height, segment_size)
        
        # Game state
        self.score = 0
        self.game_over = False
        self.clock = pygame.time.Clock()
        
        # Initialize pygame display
        pygame.display.set_caption("Python Snake Game")
        self.screen = pygame.display.set_mode((screen_width, screen_height))
        
    def handle_input(self) -> None:
        """
        Handle keyboard input for snake direction changes.
        
        Processes pygame events to detect key presses and update
        the snake's movement direction accordingly.
        """
        for event in pygame.event.get():
            if event.type == pygame.QUIT:
                self.game_over = True
            elif event.type == pygame.KEYDOWN:
                if event.key == pygame.K_UP:
                    self.snake.change_direction((0, -1))
                elif event.key == pygame.K_DOWN:
                    self.snake.change_direction((0, 1))
                elif event.key == pygame.K_LEFT:
                    self.snake.change_direction((-1, 0))
                elif event.key == pygame.K_RIGHT:
                    self.snake.change_direction((1, 0))

    def update(self) -> None:
        """
        Update the game state for one frame.
        
        This method handles snake movement, collision detection,
        and food consumption logic.
        """
        if self.game_over:
            return
            
        # Move the snake
        self.snake.move()
        
        # Check for collisions
        if self.collision.check_boundary_collision(self.snake):
            self.game_over = True
            
        if self.collision.check_self_collision(self.snake):
            self.game_over = True
            
        # Check if snake ate food
        if self.collision.check_collision(self.snake, self.food):
            self.snake.grow()
            self.score += 1
            self.food.generate_food()
            
    def render(self) -> None:
        """
        Render all game elements to the screen.
        
        Draws the snake, food, and score onto the game window.
        """
        # Fill screen with black background
        self.screen.fill((0, 0, 0))
        
        # Draw snake
        for segment in self.snake.get_segments():
            pygame.draw.rect(
                self.screen,
                (0, 255, 0),  # Green color
                pygame.Rect(segment[0], segment[1], self.segment_size, self.segment_size)
            )
            
        # Draw food
        food_pos = self.food.get_position()
        pygame.draw.rect(
            self.screen,
            (255, 0, 0),  # Red color
            pygame.Rect(food_pos[0], food_pos[1], self.segment_size, self.segment_size)
        )
        
        # Draw score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self.score}", True, (255, 255, 255))
        self.screen.blit(score_text, (10, 10))
        
        # Update display
        pygame.display.flip()
        
    def run_game(self) -> str:
        """
        Run the main game loop.
        
        Controls the flow of the game by handling input, updating state,
        rendering graphics, and managing game over conditions.
        
        Returns:
            A string indicating the outcome of the game ("game_over" or "quit")
        """
        running = True
        
        while running and not self.game_over:
            self.handle_input()
            self.update()
            self.render()
            self.clock.tick(10)  # Control game speed
            
        # Clean up and return result
        pygame.display.quit()
        pygame.quit()
        
        if self.game_over:
            return "game_over"
        else:
            return "quit"