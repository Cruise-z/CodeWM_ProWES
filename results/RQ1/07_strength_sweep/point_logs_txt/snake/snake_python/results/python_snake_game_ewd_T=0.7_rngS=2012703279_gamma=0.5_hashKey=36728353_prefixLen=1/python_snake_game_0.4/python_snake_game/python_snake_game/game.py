"""
Game orchestration module for the Python Snake Game.

This module handles the main game loop, event processing, rendering,
and coordination between game entities.
"""

import pygame
from typing import Tuple
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


class Game:
    """
    Main game class that orchestrates the game lifecycle.
    
    This class manages the game loop, handles user input, updates game state,
    and renders the game elements on screen.
    """
    
    def __init__(self, screen_width: int = 800, screen_height: int = 600,
                 grid_size: int = 20) -> None:
        """
        Initialize the Game with screen and grid parameters.
        
        Args:
            screen_width: Width of the game screen in pixels
            screen_height: Height of the game screen in pixels
            grid_size: Size of each grid cell in pixels
        """
        # Game configuration
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.grid_size = grid_size
        
        # Initialize game objects
        self.snake = Snake(segment_size=grid_size)
        self.food = Food(grid_size=grid_size, screen_width=screen_width,
                         screen_height=screen_height)
        self.collision = Collision(screen_width=screen_width,
                                   screen_height=screen_height,
                                   grid_size=grid_size)
        
        # Game state
        self.running = False
        self.score = 0
        
        # Pygame setup
        pygame.init()
        self.screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Python Snake Game")
        self.clock = pygame.time.Clock()
        
    def handle_events(self) -> None:
        """
        Handle user input events during the game.
        
        Processes keyboard input to change snake direction and handle quit events.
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
                    
    def update(self) -> None:
        """
        Update game state for one frame.
        
        Moves the snake, checks for collisions, and handles food consumption.
        """
        # Move the snake
        self.snake.move()
        
        # Check for food collision
        if self.collision.check_snake_food_collision(self.snake, self.food):
            # Grow the snake and generate new food
            self.snake.grow()
            self.food.generate_food()
            self.score += 10
            
        # Check for game over conditions
        if self.collision.check_game_over(self.snake):
            self.running = False
            
    def render(self) -> None:
        """
        Render all game elements to the screen.
        
        Draws the snake, food, and score display on the game surface.
        """
        # Fill the screen with black background
        self.screen.fill((0, 0, 0))
        
        # Draw snake segments
        for segment in self.snake.get_all_segments():
            pygame.draw.rect(self.screen, (0, 255, 0),
                            pygame.Rect(segment[0], segment[1],
                                      self.grid_size, self.grid_size))
            
        # Draw food
        food_pos = self.food.get_position()
        pygame.draw.rect(self.screen, (255, 0, 0),
                        pygame.Rect(food_pos[0], food_pos[1],
                                  self.grid_size, self.grid_size))
        
        # Draw score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self.score}", True, (255, 255, 255))
        self.screen.blit(score_text, (10, 10))
        
        # Update the display
        pygame.display.flip()
        
    def run_game(self) -> None:
        """
        Run the main game loop.
        
        Initializes the game state and continues running until the game ends.
        """
        self.running = True
        
        while self.running:
            # Handle user input
            self.handle_events()
            
            # Update game state
            self.update()
            
            # Render game elements
            self.render()
            
            # Control game speed
            self.clock.tick(10)  # 10 FPS
            
        # Clean up resources
        pygame.quit()