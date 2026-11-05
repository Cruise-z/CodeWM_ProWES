"""
Game orchestration module for the Python Snake Game.

This module implements the Game class which manages the game lifecycle,
handles user input, updates game state, and renders the game components.
"""

import pygame
from typing import Tuple
from .snake import Snake
from .food import Food
from .collision import Collision


class Game:
    """
    Main game class that orchestrates the snake game.
    
    This class handles the game loop, user input, game state updates,
    and rendering of game components.
    """

    def __init__(self, screen_width: int = 800, screen_height: int = 600,
                 grid_size: int = 20, initial_speed: int = 10) -> None:
        """
        Initialize the game with specified parameters.
        
        Args:
            screen_width: Width of the game screen in pixels
            screen_height: Height of the game screen in pixels
            grid_size: Size of the grid cells in pixels
            initial_speed: Initial speed of the snake in segments per second
        """
        # Game window settings
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.grid_size = grid_size
        self.initial_speed = initial_speed
        
        # Initialize pygame
        pygame.init()
        
        # Create game window
        self.screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Python Snake Game")
        
        # Game objects
        self.snake = Snake(segment_size=grid_size)
        self.food = Food(grid_size=grid_size, screen_width=screen_width, 
                         screen_height=screen_height)
        self.collision = Collision(screen_width=screen_width, 
                                   screen_height=screen_height, 
                                   grid_size=grid_size)
        
        # Game state
        self.running = False
        self.score = 0
        self.clock = pygame.time.Clock()
        
        # Game speed settings
        self.base_speed = initial_speed
        self.current_speed = initial_speed

    def handle_input(self) -> None:
        """
        Handle user input for changing snake direction.
        
        Processes keyboard events to change the snake's direction.
        """
        for event in pygame.event.get():
            if event.type == pygame.QUIT:
                self.running = False
            elif event.type == pygame.KEYDOWN:
                if event.key == pygame.K_UP:
                    self.snake.change_direction((0, -self.grid_size))
                elif event.key == pygame.K_DOWN:
                    self.snake.change_direction((0, self.grid_size))
                elif event.key == pygame.K_LEFT:
                    self.snake.change_direction((-self.grid_size, 0))
                elif event.key == pygame.K_RIGHT:
                    self.snake.change_direction((self.grid_size, 0))

    def update_game_state(self) -> None:
        """
        Update the game state for one frame.
        
        Handles snake movement, collision detection, and food consumption.
        """
        # Move the snake
        self.snake.move()
        
        # Check for food collision
        if self.collision.check_food_collision(self.snake, self.food):
            self.snake.grow()
            self.food.reset()
            self.score += 1
            
            # Increase speed slightly with each food eaten
            self.current_speed = min(self.base_speed + self.score // 3, 20)
        
        # Check for wall collision
        if self.collision.check_wall_collision(self.snake):
            self.running = False
        
        # Check for self collision
        if self.collision.check_self_collision(self.snake):
            self.running = False

    def render(self) -> None:
        """
        Render all game components to the screen.
        
        Draws the snake, food, and score onto the game window.
        """
        # Fill the screen with black background
        self.screen.fill((0, 0, 0))
        
        # Draw snake
        for segment in self.snake.get_segments():
            pygame.draw.rect(self.screen, (0, 255, 0), 
                            pygame.Rect(segment[0], segment[1], 
                                      self.grid_size, self.grid_size))
        
        # Draw food
        food_pos = self.food.get_position()
        pygame.draw.rect(self.screen, (255, 0, 0), 
                        pygame.Rect(food_pos[0], food_pos[1], 
                                  self.grid_size, self.grid_size))
        
        # Display score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self.score}", True, (255, 255, 255))
        self.screen.blit(score_text, (10, 10))
        
        # Update display
        pygame.display.flip()

    def run_game(self) -> None:
        """
        Run the main game loop.
        
        Initializes the game state and continues running until the game ends.
        """
        self.running = True
        
        while self.running:
            self.handle_input()
            self.update_game_state()
            self.render()
            
            # Control game speed
            self.clock.tick(self.current_speed)
        
        # Clean up
        pygame.quit()